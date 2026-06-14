package org.cash.liquidityhub.controller;

import lombok.RequiredArgsConstructor;
import org.cash.liquidityhub.model.BankAccount;
import org.cash.liquidityhub.service.BankAccountService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class BankAccountController {

    private final BankAccountService service;

    @PostMapping
    public BankAccount create(@RequestBody BankAccount acc) {
        return service.create(acc);
    }

    @GetMapping("/entity/{entityId}")
    public List<BankAccount> getByEntity(@PathVariable Long entityId) {
        return service.getByEntity(entityId);
    }

    @GetMapping("/total")
    public double totalBalance() {
        return service.getTotalBalance();
    }

    @PostMapping("/transfer")
    public Map<String, Object> transfer(@RequestParam Long from,
                                        @RequestParam Long to,
                                        @RequestParam Double amount) {

        return service.transfer(from, to, amount);
    }
}