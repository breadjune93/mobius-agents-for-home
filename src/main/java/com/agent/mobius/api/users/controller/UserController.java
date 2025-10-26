package com.agent.mobius.api.users.controller;

import com.agent.mobius.api.users.dto.UserDto;
import com.agent.mobius.api.users.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /** 전체 사용자 목록 조회 */
    @GetMapping
    public ResponseEntity<List<UserDto.Response>> getUsers() {
        List<UserDto.Response> responses = userService.getUsers();
        return ResponseEntity.ok(responses);
    }

    /** 사용자 조회 (ID) */
    @GetMapping("/{userCode}")
    public ResponseEntity<UserDto.Response> getUser(@PathVariable String userCode) {
        UserDto.Response response = userService.getUser(userCode);
        return ResponseEntity.ok(response);
    }

    /** 사용자 정보 수정 */
    @PutMapping("/{userCode}")
    public ResponseEntity<UserDto.Response> updateUser(@PathVariable String userCode,
                                                       @Valid @RequestBody UserDto.Update request) {
        UserDto.Response response = userService.updateUser(userCode, request);
        return ResponseEntity.ok(response);
    }

    /** 사용자 삭제 */
    @DeleteMapping("/{userCode}")
    public ResponseEntity<Void> deleteUser(@PathVariable String userCode) {
        userService.deleteUser(userCode);
        return ResponseEntity.noContent().build();
    }
}
