package com.tnsif.Admin.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.tnsif.Admin.entity.Admin;
import com.tnsif.Admin.service.AdminService;

import jakarta.persistence.NoResultException;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService service;

    // Get all admins
    @GetMapping
    public List<Admin> list() {
        return service.getAll();
    }

    // Get admin by ID
    @GetMapping("/{id}")
    public ResponseEntity<Admin> get(@PathVariable int id) {
        try {
            Admin admin = service.get(id);
            return new ResponseEntity<>(admin, HttpStatus.OK);
        } catch (NoResultException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Add new admin
    @PostMapping
    public void add(@RequestBody Admin newAdmin) {
        service.save(newAdmin);
    }

    // Update an admin
    @PutMapping("/{id}")
    public ResponseEntity<Admin> update(@PathVariable int id, @RequestBody Admin updatedAdmin) {
        try {
            Admin existingAdmin = service.get(id);

            // We do NOT change adminId
            existingAdmin.setUsername(updatedAdmin.getUsername());
            existingAdmin.setPassword(updatedAdmin.getPassword());
            existingAdmin.setFullName(updatedAdmin.getFullName());
            existingAdmin.setEmail(updatedAdmin.getEmail());
            existingAdmin.setPhone(updatedAdmin.getPhone());
            existingAdmin.setRole(updatedAdmin.getRole());

            service.update(existingAdmin);
            return new ResponseEntity<>(existingAdmin, HttpStatus.OK);
        } catch (NoResultException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Delete admin
    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        service.delete(id);
    }

}
