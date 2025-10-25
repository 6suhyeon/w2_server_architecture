package kr.hhplus.be.server.concert.controller;

import jakarta.validation.constraints.Positive;
import kr.hhplus.be.server.common.response.ApiResponse;
import kr.hhplus.be.server.concert.domain.dto.response.ConcertScheduleResponse;
import kr.hhplus.be.server.concert.service.ConcertScheduleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/concert-schedule")
@Validated
public class ConcertScheduleController {

    private final ConcertScheduleService concertScheduleService;

    @GetMapping("/{concertScheduleId}/seats")
    public ApiResponse<ConcertScheduleResponse.Seats> getAvailableSeats(
            @PathVariable("concertScheduleId") @Positive Long concertScheduleId) {
        log.info("콘서트 예약 가능 좌석 조회 API - concertScheduleId : {}", concertScheduleId);

        ConcertScheduleResponse.Seats response = concertScheduleService.getAvailableSeats(concertScheduleId);

        return ApiResponse.success("예약 가능 좌석 조회 성공", response);
    }
}
