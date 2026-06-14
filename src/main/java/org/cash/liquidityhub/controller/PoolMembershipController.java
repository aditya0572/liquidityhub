package org.cash.liquidityhub.controller;

import lombok.RequiredArgsConstructor;
import org.cash.liquidityhub.model.PoolMembership;
import org.cash.liquidityhub.service.PoolMembershipService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pool-members")
@RequiredArgsConstructor
public class PoolMembershipController {

    private final PoolMembershipService service;

    @GetMapping("/{poolId}")
    public List<PoolMembership> getByPool(@PathVariable Long poolId) {
        return service.getByPool(poolId);
    }

    @PostMapping
    public PoolMembership create(@RequestBody PoolMembership membership) {
        return service.save(membership);
    }
}
