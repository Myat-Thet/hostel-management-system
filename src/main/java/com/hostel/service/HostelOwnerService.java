package com.hostel.service;

import java.util.List;
import com.hostel.entity.HostelOwner;

public interface HostelOwnerService {

    List<HostelOwner> getAllOwners();

    HostelOwner getOwnerById(Long id);

    HostelOwner createOwner(HostelOwner owner);

    HostelOwner updateOwner(Long id, HostelOwner owner);

    void deleteOwner(Long id);
}
