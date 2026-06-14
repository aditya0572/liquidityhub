package org.cash.liquidityhub.service;

import lombok.RequiredArgsConstructor;
import org.cash.liquidityhub.model.DailyPosition;
import org.cash.liquidityhub.repository.DailyPositionRepository;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class DailyPositionService {

    private final DailyPositionRepository repo;
    public DailyPosition create(DailyPosition dp) {

        double closing = dp.getOpeningBalance()
                + dp.getTotalCredits()
                - dp.getTotalDebits();

        dp.setClosingBalance(closing);
        dp.setStatus("CONFIRMED");

        return repo.save(dp);
    }
}


