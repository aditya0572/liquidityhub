package org.cash.liquidityhub.controller;

import lombok.RequiredArgsConstructor;
import org.cash.liquidityhub.model.PlacementRollover;
import org.cash.liquidityhub.service.PlacementRolloverService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/rollovers")
@RequiredArgsConstructor
public class PlacementRolloverController {

    private final PlacementRolloverService service;

    @PostMapping
    public PlacementRollover rollover(@RequestBody PlacementRollover r) {
        return service.execute(r);
    }
}
