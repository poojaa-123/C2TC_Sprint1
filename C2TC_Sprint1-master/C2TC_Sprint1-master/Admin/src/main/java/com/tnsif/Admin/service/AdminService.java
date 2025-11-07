package com.tnsif.Admin.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.Admin.entity.Admin;
import com.tnsif.Admin.repository.AdminRepository;

import java.util.List;
import java.util.Optional;

@Service
public class AdminService {
	
	@Autowired
	private AdminRepository repo;
	
	// Get all admins
	public List<Admin> getAll() {
		return repo.findAll();
	}
	
	// Get admin by ID
	public Admin get(int id) {
		Optional<Admin> admin = repo.findById(id);
		return admin.orElseThrow(() -> new RuntimeException("Admin not found with id: " + id));
	}
	
	// Add new admin
	public void save(Admin admin) {
		repo.save(admin);
	}
	
	// Update admin (save also works here)
	public void update(Admin admin) {
		repo.save(admin);
	}
	
	// Delete admin
	public void delete(int id) {
		repo.deleteById(id);
	}

	// Extra: for login or validation
	public Admin findByUsername(String username) {
		return repo.findByUsername(username);
	}
}
