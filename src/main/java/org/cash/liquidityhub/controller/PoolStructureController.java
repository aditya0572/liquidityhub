package org.cash.liquidityhub.controller;

import lombok.RequiredArgsConstructor;
import org.cash.liquidityhub.model.PoolStructure;
import org.cash.liquidityhub.service.PoolStructureService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


    @RestController
    @RequestMapping("/api/pools")
    @RequiredArgsConstructor
    public class PoolStructureController {

        private final PoolStructureService service;

        @PostMapping
        public PoolStructure create(@RequestBody PoolStructure pool) {
            return service.create(pool);
        }

}
