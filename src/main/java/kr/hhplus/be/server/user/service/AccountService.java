package kr.hhplus.be.server.user.service;

import jakarta.persistence.OptimisticLockException;
import kr.hhplus.be.server.common.exception.BusinessException;
import kr.hhplus.be.server.common.exception.ErrorCode;
import kr.hhplus.be.server.user.domain.dto.request.ChargeBalanceRequest;
import kr.hhplus.be.server.user.domain.Account;
import kr.hhplus.be.server.user.domain.dto.response.AccountResponse;
import kr.hhplus.be.server.user.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AccountService {

    private final AccountRepository accountRepository;

    /**
     * 계좌(잔액) 조회
     */
    public AccountResponse.Accounts getAccounts(Long userId) {
        // 계좌 정보 조회
        List<Account> accounts = accountRepository.findAllByUserId(userId);

        // Dto로 변환해서 반환
        List<AccountResponse.Accounts.AccountInfo> accountInfos = accounts.stream()
                .map(AccountResponse.Accounts.AccountInfo::from)
                .toList();

        return AccountResponse.Accounts.from(accountInfos);
    }

    /**
     * 잔액 충전
     */
    @Retryable(
            value = {OptimisticLockException.class},
            maxAttempts = 3,
            backoff = @Backoff(delay = 100)
    )
    @Transactional
    public AccountResponse.Charge chargeBalance(Long userId, ChargeBalanceRequest request) {
        // 계좌 조회
        Account account = accountRepository.findByIdAndUserId(request.getAccountId(), userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.ACCOUNT_NOT_FOUND));

        // 잔액 충전
        account.charge(request.getAmount());

        // dto 반환
        return AccountResponse.Charge.of(account, request.getAmount());
    }
}
