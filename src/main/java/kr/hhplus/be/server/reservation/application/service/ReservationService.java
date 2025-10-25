package kr.hhplus.be.server.reservation.application.service;

import kr.hhplus.be.server.common.exception.BusinessException;
import kr.hhplus.be.server.common.exception.ErrorCode;
import kr.hhplus.be.server.concert.domain.Seat;
import kr.hhplus.be.server.reservation.application.port.in.ReserveSeatUseCase;
import kr.hhplus.be.server.reservation.application.port.in.command.ReserveSeatCommand;
import kr.hhplus.be.server.reservation.application.port.out.ReservationPort;
import kr.hhplus.be.server.reservation.application.port.out.SeatPort;
import kr.hhplus.be.server.reservation.domain.Reservation;
import kr.hhplus.be.server.reservation.domain.dto.response.ReservationResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReservationService implements ReserveSeatUseCase {

    private final SeatPort seatPort;
    private final ReservationPort reservationPort;

    /**
     * 좌석 예약
     */
    @Override
    @Transactional
    public ReservationResponse.Create execute(ReserveSeatCommand command) {
        Seat seat = seatPort.findByIdWithLock(command.getSeatId())
                .orElseThrow(() -> new BusinessException(ErrorCode.SEAT_NOT_FOUND));

        // 좌석 예약 가능 상태 조회
        validationSeatStatus(seat);

        // 좌석 예약중 상태로 변경
        seat.reserve();

        // 예약 생성 후 저장
        Reservation reservation = Reservation.Create(command.getUserId(), seat);
        reservationPort.save(reservation);

        // 예약 Dto 반환
        return ReservationResponse.Create.from(reservation);
    }

    private static void validationSeatStatus(Seat seat) {
        if (!seat.isAvailable()) {
            log.warn("좌석 예약 실패 - 이미 예약된 좌석 : seatId = {}, status  = {}", seat.getId(), seat.getStatus());
            throw new BusinessException(ErrorCode.SEAT_NOT_AVAILABLE);
        }
    }
}
