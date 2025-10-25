package kr.hhplus.be.server.concert.repository;

import kr.hhplus.be.server.concert.domain.ConcertSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConcertScheduleRepository extends JpaRepository<ConcertSchedule, Long> {

    // concertId를 통해 스케줄 조회
    @Query("SELECT cs FROM ConcertSchedule cs " +
            "JOIN FETCH cs.concert c " +
            "WHERE c.id = :concertId")
    List<ConcertSchedule> findByConcertIdWithFetch(@Param("concertId") Long concertId);
}
