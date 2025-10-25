package kr.hhplus.be.server.user.domain.dto.response;

import kr.hhplus.be.server.user.domain.Account;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

public class AccountResponse {

    /**
     * 잔액 조회 Response
     */
    @Getter
    @AllArgsConstructor
    public static class Accounts {
        private List<AccountInfo> accounts;

        public static Accounts from(List<AccountInfo> accountInfos) {
            return new Accounts(accountInfos);
        }

        @Getter
        @AllArgsConstructor
        public static class AccountInfo {
            private Long accountId;
            private int balance;
            private LocalDateTime updatedAt;

            public static AccountInfo from(Account account) {
                return new AccountInfo(account.getId(), account.getBalance(), account.getModifiedAt());
            }
        }
    }

    /**
     * 잔액 충전 Response
     */
    @Getter
    @AllArgsConstructor
    public static class Charge {
        private Long accountId;
        private Integer chargedAmount;
        private Integer currentBalance;

        public static Charge of(Account account, Integer chargedAmount) {
            return new Charge(account.getId(), chargedAmount, account.getBalance());
        }
    }
}
