package com.agent.mobius.api.users.service;

import com.agent.mobius.api.users.dto.UserDto;
import com.agent.mobius.api.users.repository.UserRepository;
import com.agent.mobius.common.domain.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    /** 전체 사용자 목록 조회 */
    public List<UserDto.Response> getUsers() {
        return userRepository.findAll().stream()
                .map(UserDto.Response::from)
                .collect(Collectors.toList());
    }

    /** 사용자 조회 */
    public UserDto.Response getUser(String userCode) {
        User user = userRepository.findById(userCode)
                .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다: " + userCode));
        return UserDto.Response.from(user);
    }

    /** 사용자 정보 수정 */
    @Transactional
    public UserDto.Response updateUser(String userCode, UserDto.Update request) {
        User user = userRepository.findById(userCode)
                .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다: " + userCode));

        // 등급 변경
        if (request.getRoleId() != null) {
            user.setRoleId(request.getRoleId());
        }

        // 활성화 상태 변경
        if (request.getIsActive() != null) {
            user.setIsActive(request.getIsActive());
        }
        return UserDto.Response.from(user);
    }

    /** 사용자 삭제 */
    @Transactional
    public void deleteUser(String userCode) {
        User user = userRepository.findById(userCode)
                .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다: " + userCode));
        userRepository.delete(user);
    }
}
