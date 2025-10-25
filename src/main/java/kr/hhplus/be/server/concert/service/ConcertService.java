package kr.hhplus.be.server.concert.service;

import kr.hhplus.be.server.common.exception.BusinessException;
import kr.hhplus.be.server.common.exception.ErrorCode;
import kr.hhplus.be.server.concert.domain.Concert;
import kr.hhplus.be.server.concert.domain.ConcertSchedule;
import kr.hhplus.be.server.concert.domain.dto.response.ConcertResponse;
import kr.hhplus.be.server.concert.repository.ConcertRepository;
import kr.hhplus.be.server.concert.repository.ConcertScheduleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ConcertService {

    private final ConcertRepository concertRepository;
    private final ConcertScheduleRepository concertScheduleRepository;

    // 예약 날짜 조회
    public ConcertResponse.ConcertSchedules getAvailableDates(Long concertId) {
        Concert concert = concertRepository.findById(concertId)
                .orElseThrow(() -> new BusinessException(ErrorCode.CONCERT_NOT_FOUND));

        List<ConcertSchedule> schedules = concertScheduleRepository.findByConcertIdWithFetch(concert.getId());

        List<ConcertResponse.ConcertSchedules.ConcertScheduleInfo> scheduleDtos = schedules.stream()
                .map(ConcertResponse.ConcertSchedules.ConcertScheduleInfo::from)
                .collect(Collectors.toList());

        return ConcertResponse.ConcertSchedules.from(concert, scheduleDtos);
    }
}
