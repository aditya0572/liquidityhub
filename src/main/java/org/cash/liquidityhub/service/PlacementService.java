package org.cash.liquidityhub.service;

import lombok.RequiredArgsConstructor;
import org.cash.liquidityhub.model.Placement;
import org.cash.liquidityhub.repository.PlacementRepository;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class PlacementService {
    private final PlacementRepository repo;
    public Placement create(Placement p) {
        double interest = (p.getPrincipal() * p.getInterestRate()) / 100;
        p.setExpectedInterest(interest);

        return repo.save(p);
    }
}



