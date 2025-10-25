package kr.hhplus.be.server.payment.adaptor.out;

import kr.hhplus.be.server.payment.application.port.out.AccountPort;
import kr.hhplus.be.server.user.domain.Account;
import kr.hhplus.be.server.user.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class AccountAdaptor implements AccountPort {

    private final AccountRepository accountRepository;

    @Override
    public Optional<Account> findByIdAndUserId(Long accountId, Long userId) {
        return accountRepository.findByIdAndUserId(accountId, userId);
    }

    @Override
    public void save(Account account) {
        accountRepository.save(account);
    }
}
