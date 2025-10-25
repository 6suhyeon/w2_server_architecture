package kr.hhplus.be.server.reservation.adaptor.in.web;

import jakarta.validation.Valid;
import kr.hhplus.be.server.auth.AuthUser;
import kr.hhplus.be.server.common.response.ApiResponse;
import kr.hhplus.be.server.reservation.application.port.in.ReserveSeatUseCase;
import kr.hhplus.be.server.reservation.application.port.in.command.ReserveSeatCommand;
import kr.hhplus.be.server.reservation.domain.dto.request.CreateReservationRequest;
import kr.hhplus.be.server.reservation.domain.dto.response.ReservationResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@RequiredArgsConstructor
@Validated
@RequestMapping("/reservation")
public class ReservationController {

    private final ReserveSeatUseCase reserveSeatUseCase;

    /**
     * 좌석 예약
     */
    @PostMapping
    public ApiResponse<ReservationResponse.Create> createReservation(
            @AuthenticationPrincipal AuthUser authUser,
            @Valid @RequestBody CreateReservationRequest request) {
        log.info("좌석 예약 요청 API - seatId = {}", request.getSeatId());

        ReserveSeatCommand command = new ReserveSeatCommand(
                authUser.getUserId(),
                request.getSeatId()
        );

        ReservationResponse.Create response = reserveSeatUseCase.execute(command);
        return ApiResponse.success("좌석 예약 요청 성공", response);
    }
}
