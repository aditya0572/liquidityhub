package org.cash.liquidityhub.repository;

import org.cash.liquidityhub.model.PlacementRollover;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlacementRolloverRepository extends JpaRepository<PlacementRollover, Long> {
    List<PlacementRollover> findByPlacementId(Long placementId);
}
