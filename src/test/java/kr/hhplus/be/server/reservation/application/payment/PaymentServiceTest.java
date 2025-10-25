package kr.hhplus.be.server.reservation.application.payment;

import kr.hhplus.be.server.common.exception.BusinessException;
import kr.hhplus.be.server.common.exception.ErrorCode;
import kr.hhplus.be.server.concert.domain.Concert;
import kr.hhplus.be.server.concert.domain.ConcertSchedule;
import kr.hhplus.be.server.concert.domain.Seat;
import kr.hhplus.be.server.payment.application.port.in.command.PaymentCommand;
import kr.hhplus.be.server.payment.application.port.out.AccountPort;
import kr.hhplus.be.server.payment.application.port.out.PaymentPort;
import kr.hhplus.be.server.payment.application.service.PaymentService;
import kr.hhplus.be.server.payment.domain.Payment;
import kr.hhplus.be.server.payment.domain.dto.response.PaymentResponse;
import kr.hhplus.be.server.payment.domain.enums.PaymentStatus;
import kr.hhplus.be.server.reservation.application.port.out.ReservationPort;
import kr.hhplus.be.server.reservation.domain.Reservation;
import kr.hhplus.be.server.reservation.domain.enums.ReservationStatus;
import kr.hhplus.be.server.user.domain.Account;
import kr.hhplus.be.server.user.domain.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
@DisplayName("결제 처리 UseCase 테스트")
public class PaymentServiceTest {

    @Mock
    private ReservationPort reservationPort;
    @Mock
    private AccountPort accountPort;
    @Mock
    private PaymentPort paymentPort;

    @InjectMocks
    private PaymentService processPaymentService;

    private Account account;
    private Reservation reservation;

    @BeforeEach
    void setUp() {
        User user = User.create("유수현", "password");
        account = Account.create(500000, user);

        Concert concert = Concert.create("BTS 콘서트", "설명");
        ConcertSchedule schedule = ConcertSchedule.create(
                LocalDateTime.of(2025, 6, 1, 18, 0),
                "잠실", 50, 40, 150000, concert);
        Seat seat = Seat.create(1, schedule);
        seat.reserve();

        reservation = new Reservation(1L, ReservationStatus.PENDING,
                LocalDateTime.now(), LocalDateTime.now().plusMinutes(5), seat, 1L);
    }

    @Test
    @DisplayName("결제 성공")
    void processPayment_Success() {
        // given
        PaymentCommand command = new PaymentCommand(1L, 1L, 1L);
        given(reservationPort.findByIdAndUserIdWithSeat(1L, 1L)).willReturn(Optional.of(reservation));
        given(accountPort.findByIdAndUserId(1L, 1L)).willReturn(Optional.of(account));
        given(paymentPort.save(any(Payment.class))).will(invocation -> {
            Payment arg = invocation.getArgument(0);
            return new Payment(1L, arg.getAmount(), PaymentStatus.COMPLETED, reservation, account);
        });

        // when
        PaymentResponse.Create response = processPaymentService.execute(command);

        // then
        assertThat(response.getAmount()).isEqualTo(150000);
        assertThat(response.getRemainingBalance()).isEqualTo(350000);
        assertThat(account.getBalance()).isEqualTo(350000);
        assertThat(reservation.getStatus()).isEqualTo(ReservationStatus.CONFIRMED);
        verify(paymentPort).save(any(Payment.class));
    }

    @Test
    @DisplayName("결제 실패 - 예약 없음")
    void processPayment_Fail_ReservationNotFound() {
        // given
        PaymentCommand command = new PaymentCommand(1L, 999L, 1L);
        given(reservationPort.findByIdAndUserIdWithSeat(999L, 1L)).willReturn(Optional.empty());

        // when & then
        assertThatThrownBy(() -> processPaymentService.execute(command))
                .isInstanceOf(BusinessException.class)
                .extracting("errorCode")
                .isEqualTo(ErrorCode.RESERVATION_NOT_FOUND);
    }

    @Test
    @DisplayName("결제 실패 - 잔액 부족")
    void processPayment_Fail_InsufficientBalance() {
        // given
        Account poorAccount = Account.create(100000, account.getUser());
        PaymentCommand command = new PaymentCommand(1L, 1L, 1L);
        given(reservationPort.findByIdAndUserIdWithSeat(1L, 1L)).willReturn(Optional.of(reservation));
        given(accountPort.findByIdAndUserId(1L, 1L)).willReturn(Optional.of(poorAccount));

        // when & then
        assertThatThrownBy(() -> processPaymentService.execute(command))
                .isInstanceOf(BusinessException.class)
                .extracting("errorCode")
                .isEqualTo(ErrorCode.INSUFFICIENT_BALANCE);
    }

    @Test
    @DisplayName("결제 실패 - 이미 확정된 예약")
    void processPayment_Fail_AlreadyConfirmed() {
        // given
        reservation.confirm();
        PaymentCommand command = new PaymentCommand(1L, 1L, 1L);
        given(reservationPort.findByIdAndUserIdWithSeat(1L, 1L)).willReturn(Optional.of(reservation));

        // when & then
        assertThatThrownBy(() -> processPaymentService.execute(command))
                .isInstanceOf(BusinessException.class)
                .extracting("errorCode")
                .isEqualTo(ErrorCode.SEAT_NOT_AVAILABLE);
    }
}
