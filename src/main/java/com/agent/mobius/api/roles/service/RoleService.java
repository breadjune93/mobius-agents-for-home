package com.agent.mobius.api.roles.service;

import com.agent.mobius.api.roles.dto.RoleDto;
import com.agent.mobius.api.roles.repository.RoleRepository;
import com.agent.mobius.common.domain.Role;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class RoleService {

    private final RoleRepository roleRepository;

    /** 전체 역할 목록 조회 */
    public List<RoleDto.Response> getRoles() {
        return roleRepository.findAll().stream()
                .map(RoleDto.Response::from)
                .collect(Collectors.toList());
    }

    /** 역할 조회 */
    public RoleDto.Response getRole(Integer id) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("역할을 찾을 수 없습니다: " + id));
        return RoleDto.Response.from(role);
    }

    /** 역할 생성 */
    @Transactional
    public RoleDto.Response createRole(RoleDto.Create request) {
        Role role = Role.builder()
                .roleName(request.getRoleName())
                .description(request.getDescription())
                .build();
        Role savedRole = roleRepository.save(role);
        return RoleDto.Response.from(savedRole);
    }

    /** 역할 정보 수정 */
    @Transactional
    public RoleDto.Response updateRole(Integer id, RoleDto.Update request) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("역할을 찾을 수 없습니다: " + id));

        if (request.getRoleName() != null) {
            role.setRoleName(request.getRoleName());
        }

        if (request.getDescription() != null) {
            role.setDescription(request.getDescription());
        }

        return RoleDto.Response.from(role);
    }

    /** 역할 삭제 */
    @Transactional
    public void deleteRole(Integer id) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("역할을 찾을 수 없습니다: " + id));
        roleRepository.delete(role);
    }
}
