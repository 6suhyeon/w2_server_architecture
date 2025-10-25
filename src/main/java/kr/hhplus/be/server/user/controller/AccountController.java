package kr.hhplus.be.server.user.controller;

import jakarta.validation.Valid;
import kr.hhplus.be.server.auth.AuthUser;
import kr.hhplus.be.server.common.response.ApiResponse;
import kr.hhplus.be.server.user.domain.dto.request.ChargeBalanceRequest;
import kr.hhplus.be.server.user.domain.dto.response.AccountResponse;
import kr.hhplus.be.server.user.service.AccountService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/account")
public class AccountController {

    private final AccountService accountService;

    /**
     * 계좌(잔액) 조회
     */
    @GetMapping("/balance")
    public ApiResponse<AccountResponse.Accounts> getAccounts(
            @AuthenticationPrincipal AuthUser authUser
            ) {
        log.info("계좌(잔액) 조회 API 호출 - userId = {}", authUser.getUserId());

        AccountResponse.Accounts response = accountService.getAccounts(authUser.getUserId());
        return ApiResponse.success("계좌(잔액) 조회 성공", response);
    }

    /**
     * 잔액 충전
     */
    @PutMapping("/charge")
    public ApiResponse<AccountResponse.Charge> chargeBalance(
            @AuthenticationPrincipal AuthUser authUser,
            @Valid @RequestBody ChargeBalanceRequest request
    ) {
        log.info("잔액 충전 API 호출 - accountId = {}, amount = {}", request.getAccountId(), request.getAmount());

        AccountResponse.Charge response = accountService.chargeBalance(authUser.getUserId(), request);
        return ApiResponse.success("잔액 충전 성공", response);
    }
}
