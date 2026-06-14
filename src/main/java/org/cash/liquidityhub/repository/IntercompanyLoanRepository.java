package org.cash.liquidityhub.repository;

import org.cash.liquidityhub.model.IntercompanyLoan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IntercompanyLoanRepository extends JpaRepository<IntercompanyLoan, Long> {
    List<IntercompanyLoan> findByLenderEntityId(Long entityId);
}
