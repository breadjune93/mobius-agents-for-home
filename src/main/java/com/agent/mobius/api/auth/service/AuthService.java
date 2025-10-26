package com.agent.mobius.api.auth.service;

import com.agent.mobius.api.auth.dto.LoginRequest;
import com.agent.mobius.api.auth.dto.LoginResponse;
import com.agent.mobius.api.users.repository.UserRepository;
import com.agent.mobius.common.domain.User;
import com.agent.mobius.common.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AuthService {

    private final UserRepository userRepository;
    private final JwtTokenProvider jwtTokenProvider;

    /**
     * 로그인
     */
    @Transactional
    public LoginResponse login(LoginRequest request) {
        // userCode로 사용자 조회
        User user = userRepository.findById(request.getUserCode())
                .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다: " + request.getUserCode()));

        // 활성화된 사용자인지 확인
        if (!user.getIsActive()) {
            throw new IllegalArgumentException("비활성화된 사용자입니다: " + request.getUserCode());
        }

        // Access Token 생성
        String accessToken = jwtTokenProvider.createAccessToken(user.getUserCode(), user.getRoleId());

        // Refresh Token 생성
        String refreshToken = jwtTokenProvider.createRefreshToken(user.getUserCode());

        // Refresh Token을 DB에 저장
        user.setRefreshToken(refreshToken);

        log.info("로그인 성공: userCode={}, username={}", user.getUserCode(), user.getUsername());

        return LoginResponse.builder()
                .userCode(user.getUserCode())
                .username(user.getUsername())
                .roleId(user.getRoleId())
                .message("로그인에 성공했습니다")
                .build();
    }

    /**
     * Refresh Token으로 Access Token 재발급
     */
    @Transactional
    public String refreshAccessToken(String refreshToken) {
        // Refresh Token 검증
        if (!jwtTokenProvider.validateToken(refreshToken)) {
            throw new IllegalArgumentException("유효하지 않은 Refresh Token입니다");
        }

        // Token에서 userCode 추출
        String userCode = jwtTokenProvider.getUserCode(refreshToken);

        // 사용자 조회
        User user = userRepository.findById(userCode)
                .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다: " + userCode));

        // DB의 Refresh Token과 일치하는지 확인
        if (!user.getRefreshToken().equals(refreshToken)) {
            throw new IllegalArgumentException("Refresh Token이 일치하지 않습니다");
        }

        // 새로운 Access Token 생성
        String newAccessToken = jwtTokenProvider.createAccessToken(user.getUserCode(), user.getRoleId());

        log.info("Access Token 재발급 완료: userCode={}", userCode);
        return newAccessToken;
    }

    /**
     * 로그아웃
     */
    @Transactional
    public void logout(String userCode) {
        User user = userRepository.findById(userCode)
                .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다: " + userCode));

        // Refresh Token 초기화
        user.setRefreshToken("");

        log.info("로그아웃 완료: userCode={}", userCode);
    }
}
