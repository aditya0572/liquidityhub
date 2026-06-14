package org.cash.liquidityhub.repository;

import org.cash.liquidityhub.model.DailyPosition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DailyPositionRepository extends JpaRepository<DailyPosition, Long> {
    List<DailyPosition> findByEntityId(Long entityId);
}
