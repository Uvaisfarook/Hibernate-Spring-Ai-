package com.petshop.service;

import com.petshop.dto.OwnerDTO;
import com.petshop.entity.Owner;
import com.petshop.exception.DuplicateOwnerException;
import com.petshop.exception.OwnerNotFoundException;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface OwnerService {

    @Transactional
    void saveOwner(Owner owner);

    void saveOwner(OwnerDTO ownerDTO) throws DuplicateOwnerException;

    OwnerDTO findOwner(int ownerId) throws OwnerNotFoundException;

    void updatePetDetails(int ownerId, String petName) throws OwnerNotFoundException;

    void deleteOwner(int ownerId) throws OwnerNotFoundException;

    List<OwnerDTO> findAllOwners();
}