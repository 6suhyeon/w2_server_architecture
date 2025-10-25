package kr.hhplus.be.server.payment.application.port.out;

import kr.hhplus.be.server.user.domain.Account;

import java.util.Optional;

public interface AccountPort {
    Optional<Account> findByIdAndUserId(Long accountId, Long userId);
    void save(Account account);
}
