package com.hostel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hostel.entity.Tenant;

@Repository
public interface TenantRepository extends JpaRepository<Tenant, Long> {

	// custom query methods လိုရင် ဒီမှာ define လုပ်နိုင်

}