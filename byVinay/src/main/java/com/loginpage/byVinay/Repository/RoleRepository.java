package com.loginpage.byVinay.Repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.loginpage.byVinay.Entity.Role;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);
}