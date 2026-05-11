package com.fulvio.web.api.repository;

import com.fulvio.web.api.entity.Credit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CreditRepository extends JpaRepository<Credit, Integer> {
}