package org.cash.liquidityhub.repository;

import org.cash.liquidityhub.model.PoolStructure;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PoolStructureRepository extends JpaRepository<PoolStructure, Long> {
}
