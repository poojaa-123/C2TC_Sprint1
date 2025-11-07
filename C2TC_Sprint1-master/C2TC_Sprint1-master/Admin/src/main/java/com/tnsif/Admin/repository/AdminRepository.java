package com.tnsif.Admin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.tnsif.Admin.entity.Admin;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Integer> {
    
    // For login or fetching admin by username
    Admin findByUsername(String username);
    
    // Optional: If you need to check email existence
    Admin findByEmail(String email);
}
