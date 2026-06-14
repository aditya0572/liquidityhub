package org.cash.liquidityhub.service;

import lombok.RequiredArgsConstructor;
import org.cash.liquidityhub.model.PoolStructure;
import org.cash.liquidityhub.repository.PoolStructureRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PoolStructureService {
    private  final PoolStructureRepository repo;
    public PoolStructure create(PoolStructure pool) {
        return repo.save(pool);
    }
}
