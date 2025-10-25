package kr.hhplus.be.server.concert.service;

import kr.hhplus.be.server.common.exception.BusinessException;
import kr.hhplus.be.server.common.exception.ErrorCode;
import kr.hhplus.be.server.concert.domain.ConcertSchedule;
import kr.hhplus.be.server.concert.domain.Seat;
import kr.hhplus.be.server.concert.domain.dto.response.ConcertScheduleResponse;
import kr.hhplus.be.server.concert.repository.ConcertScheduleRepository;
import kr.hhplus.be.server.concert.repository.SeatRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ConcertScheduleService {
    private final ConcertScheduleRepository concertScheduleRepository;
    private final SeatRepository seatRepository;

    /**
     * 콘서트 예약 가능 좌석 조회 API
     */
    public ConcertScheduleResponse.Seats getAvailableSeats(Long concertScheduleId) {
        // 콘서트 스케줄 Id를 통해 원하는 콘서트 조회
        ConcertSchedule concertSchedule = concertScheduleRepository.findById(concertScheduleId)
                .orElseThrow(() -> new BusinessException(ErrorCode.CONCERT_SCHEDULE_NOT_FOUND));

        // 찾은 콘서트를 통해 좌석 정보 조회
        List<Seat> seats = seatRepository.findAllByConcertScheduleId(concertSchedule.getId());

        // DTO 변환
        List<ConcertScheduleResponse.Seats.SeatInfo> seatInfos = seats.stream()
                .map(ConcertScheduleResponse.Seats.SeatInfo::from)
                .collect(Collectors.toList());

        return ConcertScheduleResponse.Seats.from(concertSchedule, seatInfos);
    }
}
