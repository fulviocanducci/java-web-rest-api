package com.fulvio.web.api.services;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.fulvio.web.api.entity.User;
import com.fulvio.web.api.execptions.ResourceNotFoundException;
import com.fulvio.web.api.repository.UserRepository;

import io.micrometer.common.lang.Nullable;

@Service
public class UserService {
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public User findById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));
    }

    public User findByEmail(String email) {
        return repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public List<User> findAll(@Nullable Sort sort) {
        return (sort == null)
                ? repository.findAll()
                : repository.findAll(sort);
    }

    public List<User> findAll() {
        return findAll(null);
    }

    public List<User> findAllOrderByName() {
        return findAll(Sort.by(Sort.Direction.ASC, "name"));
    }

    public User save(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return repository.save(user);
    }

    public User update(Integer id, User user) {
        User existing = findById(id);
        existing.setName(user.getName());
        existing.setEmail(user.getEmail());
        if (user.getPassword().length() > 0) {
            existing.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        return repository.save(existing);
    }

    /**
     * @param id
     */
    public void delete(Integer id) {
        User existing = findById(id);
        repository.delete(existing);
    }
}
