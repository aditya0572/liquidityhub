package org.cash.liquidityhub.controller;

import lombok.RequiredArgsConstructor;
import org.cash.liquidityhub.model.SweepExecution;
import org.cash.liquidityhub.service.SweepExecutionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sweep")
@RequiredArgsConstructor
public class SweepExecutionController {

    private final SweepExecutionService service;

    @PostMapping("/execute")
    public SweepExecution execute(@RequestParam Long poolId,
                                  @RequestParam Long headerAccountId) {

        return service.execute(poolId, headerAccountId);
    }
}