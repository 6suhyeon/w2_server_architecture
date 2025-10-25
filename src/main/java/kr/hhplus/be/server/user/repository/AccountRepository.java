package kr.hhplus.be.server.user.repository;

import kr.hhplus.be.server.user.domain.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {

    List<Account> findAllByUserId(Long userId);

    @Query("SELECT a FROM Account a " +
            "WHERE a.id = :accountId " +
            "AND a.user.id = :userId")
    Optional<Account> findByIdAndUserId(Long accountId, Long userId);
}
