package kr.hhplus.be.server.payment.application.service;

import jakarta.persistence.OptimisticLockException;
import kr.hhplus.be.server.common.exception.BusinessException;
import kr.hhplus.be.server.common.exception.ErrorCode;
import kr.hhplus.be.server.payment.application.port.in.PaymentUseCase;
import kr.hhplus.be.server.payment.application.port.in.command.PaymentCommand;
import kr.hhplus.be.server.payment.application.port.out.AccountPort;
import kr.hhplus.be.server.payment.application.port.out.PaymentPort;
import kr.hhplus.be.server.payment.domain.Payment;
import kr.hhplus.be.server.payment.domain.dto.request.CreatePaymentRequest;
import kr.hhplus.be.server.payment.domain.dto.response.PaymentResponse;
import kr.hhplus.be.server.reservation.application.port.out.ReservationPort;
import kr.hhplus.be.server.reservation.domain.Reservation;
import kr.hhplus.be.server.reservation.domain.enums.ReservationStatus;
import kr.hhplus.be.server.user.domain.Account;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PaymentService implements PaymentUseCase {
    private final ReservationPort reservationPort;
    private final AccountPort accountPort;
    private final PaymentPort paymentPort;

    @Override
    @Retryable(value = {OptimisticLockException.class}, maxAttempts = 3, backoff = @Backoff(delay = 100))
    @Transactional
    public PaymentResponse.Create execute(PaymentCommand command) {
        // 예약 조회
        Reservation reservation = reservationPort.findByIdAndUserIdWithSeat(command.getReservationId(), command.getUserId())
                .orElseThrow(() -> new BusinessException(ErrorCode.RESERVATION_NOT_FOUND));

        // 예약 검증
        // PENDING 상태가 아니면 결제 불가
        if (!reservation.getStatus().equals(ReservationStatus.PENDING)) {
            throw new BusinessException(ErrorCode.SEAT_NOT_AVAILABLE);
        }

        // 계좌 조회
        Account account = accountPort.findByIdAndUserId(command.getAccountId(), command.getUserId())
                .orElseThrow(() -> new BusinessException(ErrorCode.ACCOUNT_NOT_FOUND));

        // 결제 금액 확인
        Integer amount = reservation.getSeat().getConcertSchedule().getPrice();

        // 잔액 차감 (잔액 부족 시 예외 발생)
        account.deduct(amount);

        // 예약 상태 변경: PENDING → CONFIRMED
        reservation.confirm();

        // 좌석 상태 변경: RESERVED → COMPLETED
        reservation.getSeat().complete();

        // 8. 결제 기록 생성
        Payment payment = Payment.create(amount, reservation, account);
        paymentPort.save(payment);

        return PaymentResponse.Create.of(payment, account.getBalance());
    }
}
