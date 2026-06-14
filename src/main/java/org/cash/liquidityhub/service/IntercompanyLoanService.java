package org.cash.liquidityhub.service;

import lombok.RequiredArgsConstructor;
import org.cash.liquidityhub.model.IntercompanyLoan;
import org.cash.liquidityhub.repository.IntercompanyLoanRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class IntercompanyLoanService {
    private final IntercompanyLoanRepository repo;
    public IntercompanyLoan create(IntercompanyLoan loan) {


        loan.setOutstandingBalance(loan.getLoanAmount());
        return repo.save(loan);

    }
}
