package com.ed.your_safety_24.service.common;

import com.ed.your_safety_24.exception.ResourceNotFoundException;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Base service class to reduce code duplication
 * Provides common CRUD operations
 */
public abstract class BaseService<Entity, ID> {

    protected final JpaRepository<Entity, ID> repository;

    protected BaseService(JpaRepository<Entity, ID> repository) {
        this.repository = repository;
    }

    /**
     * Find entity by ID or throw exception
     */
    protected Entity findByIdOrThrow(ID id, String errorMessage) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(errorMessage));
    }

    /**
     * Find entity by ID or throw default exception
     */
    protected Entity findByIdOrThrow(ID id) {
        String entityName = getEntityName();
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(entityName + " with id " + id + " not found"));
    }

    /**
     * Check if entity exists or throw exception
     */
    protected void existsOrThrow(ID id, String errorMessage) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException(errorMessage);
        }
    }

    /**
     * Get all entities
     */
    protected List<Entity> findAll() {
        return repository.findAll();
    }

    /**
     * Get all entities as DTOs using mapper
     */
    protected <DTO> List<DTO> findAllAsDto(java.util.function.Function<Entity, DTO> mapper) {
        return repository.findAll().stream()
                .map(mapper)
                .collect(java.util.stream.Collectors.toList());
    }

    /**
     * Save entity
     */
    protected Entity save(Entity entity) {
        return repository.save(entity);
    }

    /**
     * Delete entity by ID
     */
    protected void deleteById(ID id) {
        existsOrThrow(id);
        repository.deleteById(id);
    }

    /**
     * Check if entity exists
     */
    protected boolean existsById(ID id) {
        return repository.existsById(id);
    }

    /**
     * Get optional entity
     */
    protected Optional<Entity> findById(ID id) {
        return repository.findById(id);
    }

    /**
     * Override this method to provide entity name for error messages
     */
    protected String getEntityName() {
        return "Entity";
    }

    /**
     * Get current authenticated user's email
     */
    protected String getCurrentUserEmail() {
        return org.springframework.security.core.context.SecurityContextHolder.getContext()
                .getAuthentication().getName();
    }

    /**
     * Check if user is authenticated
     */
    protected boolean isAuthenticated() {
        return org.springframework.security.core.context.SecurityContextHolder.getContext()
                .getAuthentication().isAuthenticated();
    }

    /**
     * Private helper for existsOrThrow without message
     */
    private void existsOrThrow(ID id) {
        String entityName = getEntityName();
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException(entityName + " with id " + id + " not found");
        }
    }
}
