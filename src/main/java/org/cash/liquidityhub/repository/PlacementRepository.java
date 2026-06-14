package org.cash.liquidityhub.repository;


import org.cash.liquidityhub.model.Placement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlacementRepository extends JpaRepository<Placement, Long> {
    List<Placement> findByEntityId(Long entityId);
}