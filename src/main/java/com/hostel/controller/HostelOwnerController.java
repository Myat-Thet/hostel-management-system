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

import com.hostel.entity.HostelOwner;
import com.hostel.service.HostelOwnerService;

@RestController
@RequestMapping("/api/owners")
public class HostelOwnerController {

	private final HostelOwnerService ownerService;

	public HostelOwnerController(HostelOwnerService ownerService) {
		this.ownerService = ownerService;
	}

	@GetMapping
	public ResponseEntity<List<HostelOwner>> getAllOwners() {
		return ResponseEntity.ok(ownerService.getAllOwners());
	}

	@GetMapping("/{id}")
	public ResponseEntity<HostelOwner> getOwner(@PathVariable Long id) {
		return ResponseEntity.ok(ownerService.getOwnerById(id));
	}

	@PostMapping
	public ResponseEntity<HostelOwner> createOwner(@RequestBody HostelOwner owner) {
		return ResponseEntity.ok(ownerService.createOwner(owner));
	}

	@PutMapping("/{id}")
	public ResponseEntity<HostelOwner> updateOwner(@PathVariable Long id, @RequestBody HostelOwner owner) {
		return ResponseEntity.ok(ownerService.updateOwner(id, owner));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteOwner(@PathVariable Long id) {
		ownerService.deleteOwner(id);
		return ResponseEntity.noContent().build();
	}
}