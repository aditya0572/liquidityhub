package org.cash.liquidityhub.repository;

import org.cash.liquidityhub.model.AccountSignatory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccountSignatoryRepository extends JpaRepository<AccountSignatory, Long> {
    List<AccountSignatory> findByAccountId(Long accountId);
}
