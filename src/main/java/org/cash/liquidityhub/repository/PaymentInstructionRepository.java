package org.cash.liquidityhub.repository;

import org.cash.liquidityhub.model.PaymentInstruction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentInstructionRepository extends JpaRepository<PaymentInstruction, Long> {
    List<PaymentInstruction> findByStatus(String status);
}
