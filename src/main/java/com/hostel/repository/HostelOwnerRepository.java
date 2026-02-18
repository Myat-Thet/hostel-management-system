package com.hostel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hostel.entity.HostelOwner;

@Repository
public interface HostelOwnerRepository extends JpaRepository<HostelOwner, Long> {
	// အပို query methods လိုရင် ဒီမှာ define လုပ်နိုင်ပါတယ်
}
