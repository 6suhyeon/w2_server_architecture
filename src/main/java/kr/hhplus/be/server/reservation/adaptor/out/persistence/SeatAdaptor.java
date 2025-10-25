package kr.hhplus.be.server.reservation.adaptor.out.persistence;

import kr.hhplus.be.server.concert.domain.Seat;
import kr.hhplus.be.server.concert.repository.SeatRepository;
import kr.hhplus.be.server.reservation.application.port.out.SeatPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class SeatAdaptor implements SeatPort {

    private final SeatRepository seatRepository;

    @Override
    public Optional<Seat> findByIdWithLock(Long seatId) {
        return seatRepository.findBySeatIdWithLock(seatId);
    }

    @Override
    public void save(Seat seat) {
        seatRepository.save(seat);
    }
}
