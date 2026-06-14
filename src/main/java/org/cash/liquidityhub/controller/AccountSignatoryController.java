package org.cash.liquidityhub.controller;

import lombok.RequiredArgsConstructor;
import org.cash.liquidityhub.model.AccountSignatory;
import org.cash.liquidityhub.service.AccountSignatoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


    @RestController
    @RequestMapping("/api/signatories")
    @RequiredArgsConstructor
    public class AccountSignatoryController {

        private final AccountSignatoryService service;

        @PostMapping
        public AccountSignatory add(@RequestBody AccountSignatory s) {
            return service.add(s);
        }

        @GetMapping("/{accountId}")
        public List<AccountSignatory> getByAccount(@PathVariable Long accountId) {
            return service.getByAccount(accountId);
        }

}
