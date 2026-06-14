package org.cash.liquidityhub.controller;

import lombok.RequiredArgsConstructor;
import org.cash.liquidityhub.model.PaymentInstruction;
import org.cash.liquidityhub.service.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService service;

    @PostMapping
    public PaymentInstruction create(@RequestBody PaymentInstruction p) {
        return service.create(p);
    }

    @PutMapping("/approve/{id}")
    public PaymentInstruction approve(@PathVariable Long id) {
        return service.approve(id);
    }

    @PutMapping("/execute/{id}")
    public PaymentInstruction execute(@PathVariable Long id) {
        return service.execute(id);
    }
}