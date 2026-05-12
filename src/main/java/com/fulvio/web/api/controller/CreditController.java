package com.fulvio.web.api.controller;

import com.fulvio.web.api.config.ApiRoutes;
import com.fulvio.web.api.dto.credit.CreditRequest;
import com.fulvio.web.api.dto.credit.CreditResponse;
import com.fulvio.web.api.entity.Credit;
import com.fulvio.web.api.mapper.CreditMapper;
import com.fulvio.web.api.services.CreditService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping(ApiRoutes.CREDITS)
public class CreditController {

    private final CreditService service;
    private final CreditMapper mapper;

    public CreditController(CreditService service, CreditMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    public Page<CreditResponse> findAll(Pageable pageable) {
        return service.findAllLight(pageable);
    }

    @GetMapping("{id}")
    public Credit findById(@PathVariable Integer id) {
        return service.findById(id);
    }

    @PostMapping
    public Credit save(@Valid @RequestBody CreditRequest request) {
        Credit credit = mapper.toEntity(request);
        return service.save(credit);
    }

    @PutMapping("{id}")
    public Credit update(@Valid @PathVariable Integer id, @RequestBody CreditRequest request) {
        Credit credit = mapper.toEntity(request);
        return service.update(id, credit);
    }

    @DeleteMapping("{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}