package kr.hhplus.be.server.reservation.application.port.out;

import kr.hhplus.be.server.concert.domain.Seat;

import java.util.Optional;

public interface SeatPort {
    Optional<Seat> findByIdWithLock(Long seatId);
    void save(Seat seat);
}
