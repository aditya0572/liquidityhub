package org.cash.liquidityhub.controller;

import lombok.RequiredArgsConstructor;
import org.cash.liquidityhub.model.IntercompanyInterest;
import org.cash.liquidityhub.service.IntercompanyInterestService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/interest")
@RequiredArgsConstructor
public class IntercompanyInterestController {

    private final IntercompanyInterestService service;

    @PostMapping
    public IntercompanyInterest record(@RequestBody IntercompanyInterest i) {
        return service.record(i);
    }
}
