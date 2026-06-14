package org.cash.liquidityhub.service;

import lombok.RequiredArgsConstructor;
import org.cash.liquidityhub.model.PoolMembership;
import org.cash.liquidityhub.repository.PoolMembershipRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class PoolMembershipService {

    private final PoolMembershipRepository repo;

    public List<PoolMembership> getByPool(Long poolId) {
        return repo.findByPoolId(poolId);
    }

    public PoolMembership save(PoolMembership membership) {
        return repo.save(membership);
    }
}


