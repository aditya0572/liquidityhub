package org.cash.liquidityhub.repository;

import org.cash.liquidityhub.model.SweepExecution;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SweepExecutionRepository extends JpaRepository<SweepExecution, Long> {
    List<SweepExecution> findByPoolId(Long poolId);
}
