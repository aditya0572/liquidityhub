package org.cash.liquidityhub.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.cash.liquidityhub.model.BankAccount;
import org.cash.liquidityhub.repository.BankAccountRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional
public class BankAccountService {

    private final BankAccountRepository repo;


    public BankAccount create(BankAccount acc) {
        acc.setStatus("ACTIVE");
        return repo.save(acc);
    }


    public List<BankAccount> getByEntity(Long entityId) {
        return repo.findByEntityId(entityId);
    }


    public double getTotalBalance() {
        return repo.findAll()
                .stream()
                .mapToDouble(BankAccount::getBalance)
                .sum();
    }

    // ✅ TRANSFER (UPDATED - NO ERROR CRASH)
    public Map<String, Object> transfer(Long from, Long to, Double amount) {

        Map<String, Object> response = new HashMap<>();

        BankAccount fromAccount = repo.findById(from)
                .orElseThrow(() -> new RuntimeException("From account not found"));

        BankAccount toAccount = repo.findById(to)
                .orElseThrow(() -> new RuntimeException("To account not found"));


        if (amount <= 0) {
            response.put("status", "FAILED");
            response.put("message", "Invalid transfer amount");
            return response;
        }


        if (fromAccount.getBalance() < amount) {
            response.put("status", "FAILED");
            response.put("message", "Insufficient balance");
            return response;
        }


        fromAccount.setBalance(fromAccount.getBalance() - amount);
        toAccount.setBalance(toAccount.getBalance() + amount);

        repo.save(fromAccount);
        repo.save(toAccount);

        response.put("status", "SUCCESS");
        response.put("message", "Transfer completed successfully");
        response.put("fromAccountBalance", fromAccount.getBalance());
        response.put("toAccountBalance", toAccount.getBalance());

        return response;
    }
}