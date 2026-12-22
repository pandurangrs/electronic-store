package com.lcwp.electronic.store.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lcwp.electronic.store.user.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {

	Role findByRoleName(String string);

}
