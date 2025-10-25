package kr.hhplus.be.server.concert.repository;

import jakarta.persistence.LockModeType;
import kr.hhplus.be.server.concert.domain.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SeatRepository extends JpaRepository<Seat, Long> {

    @Query("SELECT s FROM Seat s " +
            "JOIN FETCH s.concertSchedule cs " +
            "JOIN FETCH cs.concert " +
            "WHERE cs.id = :concertScheduleId " +
            "ORDER BY s.seatNumber")
    List<Seat> findAllByConcertScheduleId(@Param("concertScheduleId") Long concertScheduleId);


    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM Seat s " +
            "WHERE s.id = :seatId")
    Optional<Seat> findBySeatIdWithLock(@Param("seatId") Long seatId);
}
