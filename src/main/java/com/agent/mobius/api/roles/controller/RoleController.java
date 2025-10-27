package com.agent.mobius.api.roles.controller;

import com.agent.mobius.api.roles.dto.RoleDto;
import com.agent.mobius.api.roles.service.RoleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/roles")
@RequiredArgsConstructor
public class RoleController {

    private final RoleService roleService;

    /** 전체 역할 목록 조회 */
    @GetMapping
    public ResponseEntity<List<RoleDto.Response>> getRoles() {
        List<RoleDto.Response> responses = roleService.getRoles();
        return ResponseEntity.ok(responses);
    }

    /** 역할 조회 (ID) */
    @GetMapping("/{id}")
    public ResponseEntity<RoleDto.Response> getRole(@PathVariable Integer id) {
        RoleDto.Response response = roleService.getRole(id);
        return ResponseEntity.ok(response);
    }

    /** 역할 생성 */
    @PostMapping
    public ResponseEntity<RoleDto.Response> createRole(@Valid @RequestBody RoleDto.Create request) {
        RoleDto.Response response = roleService.createRole(request);
        return ResponseEntity.ok(response);
    }

    /** 역할 정보 수정 */
    @PutMapping("/{id}")
    public ResponseEntity<RoleDto.Response> updateRole(@PathVariable Integer id,
                                                       @Valid @RequestBody RoleDto.Update request) {
        RoleDto.Response response = roleService.updateRole(id, request);
        return ResponseEntity.ok(response);
    }

    /** 역할 삭제 */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRole(@PathVariable Integer id) {
        roleService.deleteRole(id);
        return ResponseEntity.noContent().build();
    }
}
