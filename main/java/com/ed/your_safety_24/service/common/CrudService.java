package com.ed.your_safety_24.service.common;

import java.util.List;

/**
 * Generic CRUD service interface to reduce code duplication
 * 
 * @param <Entity> The entity type
 * @param <ID>     The ID type
 * @param <DTO>    The DTO type
 */
public interface CrudService<Entity, ID, DTO> {

    /**
     * Get all entities as DTOs
     */
    List<DTO> findAll();

    /**
     * Get entity by ID
     */
    DTO findById(ID id);

    /**
     * Create new entity
     */
    DTO create(DTO dto);

    /**
     * Update entity by ID
     */
    DTO update(ID id, DTO dto);

    /**
     * Delete entity by ID
     */
    void delete(ID id);
}
