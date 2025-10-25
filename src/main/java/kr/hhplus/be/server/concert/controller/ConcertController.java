package kr.hhplus.be.server.concert.controller;

import jakarta.validation.constraints.Positive;
import kr.hhplus.be.server.common.response.ApiResponse;
import kr.hhplus.be.server.concert.domain.dto.response.ConcertResponse;
import kr.hhplus.be.server.concert.service.ConcertService;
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
@RequestMapping("/concert")
@Validated
public class ConcertController {

    private final ConcertService concertService;

    /**
     * 콘서트 예약 날짜 조회
     */
    @GetMapping("/{concertId}/dates")
    public ApiResponse<ConcertResponse.ConcertSchedules> getAvailableDate(
            @PathVariable("concertId") @Positive Long concertId) {
        log.info("콘서트 예약 날짜 조회 API 호출 - concertId: {}", concertId);

        ConcertResponse.ConcertSchedules response = concertService.getAvailableDates(concertId);

        return ApiResponse.success("콘서트 예약 날짜 조회 성공", response);

    }
}
