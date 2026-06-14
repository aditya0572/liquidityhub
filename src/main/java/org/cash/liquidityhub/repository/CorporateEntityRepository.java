package org.cash.liquidityhub.repository;

import org.cash.liquidityhub.model.CorporateEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CorporateEntityRepository extends JpaRepository<CorporateEntity, Long> {
    List<CorporateEntity> findByCountry(String country);
}
