package com.agent.mobius.api.roles.repository;

import com.agent.mobius.common.domain.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, Integer> {
    /** 역할명 존재 여부 확인 */
    boolean existsByRoleName(String roleName);
}
