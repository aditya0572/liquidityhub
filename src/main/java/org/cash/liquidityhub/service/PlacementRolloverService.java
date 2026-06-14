package org.cash.liquidityhub.service;

import lombok.RequiredArgsConstructor;
import org.cash.liquidityhub.model.PlacementRollover;
import org.cash.liquidityhub.repository.PlacementRolloverRepository;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class PlacementRolloverService {
    private final PlacementRolloverRepository repo;
    public PlacementRollover execute(PlacementRollover r) {
        return repo.save(r);
    }
}

