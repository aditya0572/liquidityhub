package org.cash.liquidityhub.service;

import lombok.RequiredArgsConstructor;
import org.cash.liquidityhub.model.AccountSignatory;
import org.cash.liquidityhub.repository.AccountSignatoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class AccountSignatoryService {

    private final AccountSignatoryRepository repo;
    public List<AccountSignatory> getByAccount(Long accountId) {
        return repo.findByAccountId(accountId);
    }

    public AccountSignatory add(AccountSignatory s) {
        return  repo.save(s);
    }
}



