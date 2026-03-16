package org.ufcu.account_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.ufcu.account_service.domain.Account;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
}
