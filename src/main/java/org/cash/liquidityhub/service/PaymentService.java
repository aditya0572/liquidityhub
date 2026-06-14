package org.cash.liquidityhub.service;

import lombok.RequiredArgsConstructor;
import org.cash.liquidityhub.model.PaymentInstruction;
import org.cash.liquidityhub.repository.PaymentInstructionRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentInstructionRepository repo;

    public PaymentInstruction create(PaymentInstruction p) {
        p.setStatus("PENDING");
        return repo.save(p);
    }

    public PaymentInstruction approve(Long id) {
        PaymentInstruction p = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        p.setStatus("APPROVED");
        return repo.save(p);
    }

    public PaymentInstruction execute(Long id) {
        PaymentInstruction p = repo.findById(id).get();
        p.setStatus("EXECUTED");
        return repo.save(p);


    }
}
