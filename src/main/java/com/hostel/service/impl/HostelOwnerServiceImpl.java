package com.hostel.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hostel.entity.HostelOwner;
import com.hostel.repository.HostelOwnerRepository;
import com.hostel.service.HostelOwnerService;

@Service
public class HostelOwnerServiceImpl implements HostelOwnerService {

    private final HostelOwnerRepository ownerRepository;

    public HostelOwnerServiceImpl(HostelOwnerRepository ownerRepository) {
        this.ownerRepository = ownerRepository;
    }

    @Override
    public List<HostelOwner> getAllOwners() {
        return ownerRepository.findAll();
    }

    @Override
    public HostelOwner getOwnerById(Long id) {
        return ownerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Owner not found"));
    }

    @Override
    public HostelOwner createOwner(HostelOwner owner) {
        return ownerRepository.save(owner);
    }

    @Override
    public HostelOwner updateOwner(Long id, HostelOwner owner) {
        HostelOwner existing = getOwnerById(id);
        existing.setName(owner.getName());
        existing.setPhone(owner.getPhone());
        return ownerRepository.save(existing);
    }

    @Override
    public void deleteOwner(Long id) {
        ownerRepository.deleteById(id);
    }
}
