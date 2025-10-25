package kr.hhplus.be.server.reservation.scheduler;

import kr.hhplus.be.server.concert.domain.Seat;
import kr.hhplus.be.server.concert.repository.SeatRepository;
import kr.hhplus.be.server.reservation.domain.Reservation;
import kr.hhplus.be.server.reservation.domain.enums.ReservationStatus;
import kr.hhplus.be.server.reservation.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor
public class ReservationScheduler {

    private final ReservationRepository reservationRepository;

    /**
     * 1분마다 만료된 예약 처리
     */

    @Scheduled(fixedDelay = 30000)
    @Transactional
    public void expiredReservation() {
        log.info("만료된 예약처리 실행");

        // 만료된 예약들 조회
        List<Reservation> expiredReservations = reservationRepository.findAllExpiredReservations(
                ReservationStatus.PENDING,
                LocalDateTime.now());

        // 예약 만료 처리
        for (Reservation reservation : expiredReservations) {
            reservation.expire();

            Seat seat = reservation.getSeat();
            seat.release();
        }
        log.info("만료된 예약 처리 완료 - 처리 건수: {}", expiredReservations.size());

    }
}
