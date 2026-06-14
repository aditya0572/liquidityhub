package org.cash.liquidityhub.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.cash.liquidityhub.model.PoolMembership;
import org.cash.liquidityhub.model.SweepExecution;
import org.cash.liquidityhub.repository.PoolMembershipRepository;
import org.cash.liquidityhub.repository.SweepExecutionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;


@Service
@RequiredArgsConstructor
@Transactional
public class SweepExecutionService {

    private final SweepExecutionRepository repo;
    private final PoolMembershipRepository membershipRepo;
    private final BankAccountService bankService;

    public SweepExecution execute(Long poolId, Long headerAccountId) {

        List<PoolMembership> members = membershipRepo.findByPoolId(poolId);

        double total = 0;

        for (PoolMembership m : members) {

            double excess = m.getTargetBalance() - m.getMinimumBalance();

            if (excess > 0) {
                bankService.transfer(m.getMemberAccountId(), headerAccountId, excess);
                total += excess;
            }
        }

        SweepExecution sweep = new SweepExecution();
        sweep.setPoolId(poolId);
        sweep.setExecutionDate(LocalDate.now());
        sweep.setTotalSweepAmount(total);
        sweep.setMembersSwept(members.size());
        sweep.setStatus("EXECUTED");

        return repo.save(sweep);
    }
}



