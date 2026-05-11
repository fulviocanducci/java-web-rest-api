package com.fulvio.web.api.repository;

import com.fulvio.web.api.dto.credit.CreditResponse;
import com.fulvio.web.api.entity.Credit;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CreditRepository extends JpaRepository<Credit, Integer> {
    @Query("SELECT new com.fulvio.web.api.dto.credit.CreditResponse(c.id, c.name) FROM Credit c")
    Page<CreditResponse> findAllLight(Pageable pageable);
}