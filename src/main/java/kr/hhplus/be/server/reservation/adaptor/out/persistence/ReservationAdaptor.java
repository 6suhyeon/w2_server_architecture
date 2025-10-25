package kr.hhplus.be.server.reservation.adaptor.out.persistence;

import kr.hhplus.be.server.reservation.application.port.out.ReservationPort;
import kr.hhplus.be.server.reservation.domain.Reservation;
import kr.hhplus.be.server.reservation.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ReservationAdaptor implements ReservationPort {

    private final ReservationRepository reservationRepository;

    @Override
    public Reservation save(Reservation reservation) {
        return reservationRepository.save(reservation);    }

    @Override
    public Optional<Reservation> findByIdAndUserIdWithSeat(Long reservationId, Long userId) {
        return reservationRepository.findByIdAndUserIdWithSeat(reservationId, userId);
    }
}
