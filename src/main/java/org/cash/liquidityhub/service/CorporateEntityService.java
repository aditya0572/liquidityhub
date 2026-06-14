package org.cash.liquidityhub.service;

import lombok.RequiredArgsConstructor;
import org.cash.liquidityhub.model.CorporateEntity;
import org.cash.liquidityhub.repository.CorporateEntityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CorporateEntityService {

    private final CorporateEntityRepository repo;
    public CorporateEntity create(CorporateEntity entity) {
        return repo.save(entity);
    }

    public List<CorporateEntity> getAll() {
        return repo.findAll();
    }
}



