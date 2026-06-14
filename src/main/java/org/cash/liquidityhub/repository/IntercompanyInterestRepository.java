package org.cash.liquidityhub.repository;

import org.cash.liquidityhub.model.IntercompanyInterest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IntercompanyInterestRepository extends JpaRepository<IntercompanyInterest, Long> {
    List<IntercompanyInterest> findByLoanId(Long loanId);
}
