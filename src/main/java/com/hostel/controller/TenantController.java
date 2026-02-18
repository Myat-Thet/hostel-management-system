package com.hostel.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hostel.entity.Tenant;
import com.hostel.service.TenantService;

@RestController
@RequestMapping("/api/tenants")
public class TenantController {

	private final TenantService tenantService;

	public TenantController(TenantService tenantService) {
		this.tenantService = tenantService;
	}

	@GetMapping
	public ResponseEntity<List<Tenant>> getAllTenants() {
		return ResponseEntity.ok(tenantService.getAllTenants());
	}

	@GetMapping("/{id}")
	public ResponseEntity<Tenant> getTenant(@PathVariable Long id) {
		return ResponseEntity.ok(tenantService.getTenantById(id));
	}

	@PostMapping
	public ResponseEntity<Tenant> createTenant(@RequestBody Tenant tenant) {
		return ResponseEntity.ok(tenantService.createTenant(tenant));
	}

	@PutMapping("/{id}")
	public ResponseEntity<Tenant> updateTenant(@PathVariable Long id, @RequestBody Tenant tenant) {
		return ResponseEntity.ok(tenantService.updateTenant(id, tenant));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteTenant(@PathVariable Long id) {
		tenantService.deleteTenant(id);
		return ResponseEntity.noContent().build();
	}
}