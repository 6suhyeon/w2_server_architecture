package kr.hhplus.be.server.payment.adaptor.in.web;

import jakarta.validation.Valid;
import kr.hhplus.be.server.auth.AuthUser;
import kr.hhplus.be.server.common.response.ApiResponse;
import kr.hhplus.be.server.payment.application.port.in.PaymentUseCase;
import kr.hhplus.be.server.payment.application.port.in.command.PaymentCommand;
import kr.hhplus.be.server.payment.domain.dto.request.CreatePaymentRequest;
import kr.hhplus.be.server.payment.domain.dto.response.PaymentResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/payment")
public class PaymentController {

    private final PaymentUseCase paymentUseCase;

    @PostMapping
    public ApiResponse<PaymentResponse.Create> payment(
            @AuthenticationPrincipal AuthUser authUser,
            @Valid @RequestBody CreatePaymentRequest request) {
        log.info("결제 요청 API - userId: {}, reservationId: {}, accountId: {}",
                authUser.getUserId(), request.getReservationId(), request.getAccountId());

        PaymentCommand command = new PaymentCommand(
                authUser.getUserId(),
                request.getReservationId(),
                request.getAccountId()
        );

        PaymentResponse.Create response = paymentUseCase.execute(command);

        return ApiResponse.success("결제 성공", response);
    }
}
