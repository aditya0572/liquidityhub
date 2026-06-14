package org.cash.liquidityhub.service;

import lombok.RequiredArgsConstructor;
import org.cash.liquidityhub.model.IntercompanyInterest;
import org.cash.liquidityhub.repository.IntercompanyInterestRepository;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class IntercompanyInterestService {
    private final IntercompanyInterestRepository repo;
    public IntercompanyInterest record(IntercompanyInterest i) {

        return repo.save(i);
    }
}



