package com.hexaware.amazecare.spring.rest.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.hexaware.amazecare.spring.rest.entity.Admin;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Integer> {
    
    public Optional<Admin> findByEmail(String email);
}