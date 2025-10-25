package kr.hhplus.be.server.reservation.application.port.out;

import kr.hhplus.be.server.reservation.domain.Reservation;

import java.util.Optional;

public interface ReservationPort {
    Reservation save(Reservation reservation);
    Optional<Reservation> findByIdAndUserIdWithSeat(Long reservationId, Long userId);
}
