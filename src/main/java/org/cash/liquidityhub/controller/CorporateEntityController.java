package org.cash.liquidityhub.controller;

import lombok.RequiredArgsConstructor;
import org.cash.liquidityhub.model.CorporateEntity;
import org.cash.liquidityhub.service.CorporateEntityService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

    @RestController
    @RequestMapping("/api/entities")
    @RequiredArgsConstructor
    public class CorporateEntityController {

        private final CorporateEntityService service;

        @PostMapping
        public CorporateEntity create(@RequestBody CorporateEntity entity) {

            return service.create(entity);
        }

        @GetMapping
        public List<CorporateEntity> getAll() {
            return service.getAll();
        }

}
