package com.fulvio.web.api.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Service;

import com.fulvio.web.api.dto.credit.CreditResponse;
import com.fulvio.web.api.entity.Credit;
import com.fulvio.web.api.execptions.ResourceNotFoundException;
import com.fulvio.web.api.repository.CreditRepository;

@Service
public class CreditService {

    private final CreditRepository repository;

    public CreditService(CreditRepository repository) {
        this.repository = repository;
    }

    public Credit findById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Crédito não encontrado"));
    }

    // /**
    // * @return
    // */
    public Page<CreditResponse> findAllLight(Pageable pageable) {
        return repository.findAllLight(pageable);
    }

    /**
     * @param sort
     * @return
     */
    public List<Credit> findAll(@Nullable Sort sort) {
        return (sort == null)
                ? repository.findAll()
                : repository.findAll(sort);
    }

    /**
     * @return
     */
    public List<Credit> findAll() {
        return findAll(null);
    }

    /**
     * @return
     */
    public List<Credit> findAllOrderByName() {
        return findAll(Sort.by(Sort.Direction.ASC, "name"));
    }

    /**
     * @param credit
     * @return
     */
    public Credit save(Credit credit) {
        credit.setCreatedAt(LocalDateTime.now());
        return repository.save(credit);
    }

    /**
     * @param id
     * @param credit
     * @return
     */
    public Credit update(Integer id, Credit credit) {
        Credit existing = findById(id);

        existing.setName(credit.getName());

        return repository.save(existing);
    }

    /**
     * @param id
     */
    public void delete(Integer id) {
        Credit existing = findById(id);
        repository.delete(existing);
    }
}