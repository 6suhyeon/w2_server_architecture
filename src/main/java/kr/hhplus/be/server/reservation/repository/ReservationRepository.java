package kr.hhplus.be.server.reservation.repository;

import kr.hhplus.be.server.reservation.domain.Reservation;
import kr.hhplus.be.server.reservation.domain.enums.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    @Query("SELECT r FROM Reservation r " +
            "WHERE r.status = :status " +
            "AND r.expiredAt < :now")
    List<Reservation> findAllExpiredReservations(@Param("status") ReservationStatus status, @Param("now") LocalDateTime now);

    @Query("SELECT r FROM Reservation r " +
            "JOIN FETCH r.seat s " +
            "WHERE r.id = :reservationId " +
            "AND r.userId = :userId")
    Optional<Reservation> findByIdAndUserIdWithSeat(@Param("reservationId") Long reservationId, @Param("userId") Long userId);
}
