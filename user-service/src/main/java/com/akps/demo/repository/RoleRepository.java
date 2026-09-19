package com.akps.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.akps.demo.model.Role;

public interface RoleRepository extends JpaRepository<Role, Long>{

}
