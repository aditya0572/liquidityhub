package org.cash.liquidityhub.repository;

import org.cash.liquidityhub.model.PoolMembership;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PoolMembershipRepository extends JpaRepository<PoolMembership, Long> {
    List<PoolMembership> findByPoolId(Long poolId);
}
