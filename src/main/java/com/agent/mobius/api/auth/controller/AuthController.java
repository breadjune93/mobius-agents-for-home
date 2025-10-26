package com.agent.mobius.api.auth.controller;

import com.agent.mobius.api.auth.dto.LoginRequest;
import com.agent.mobius.api.auth.dto.LoginResponse;
import com.agent.mobius.api.auth.service.AuthService;
import com.agent.mobius.common.security.JwtTokenProvider;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final JwtTokenProvider jwtTokenProvider;

    /**
     * 로그인
     */
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request,
                                               HttpServletResponse response) {
        // 로그인 처리
        LoginResponse loginResponse = authService.login(request);

        // Access Token 생성 (이미 AuthService에서 생성했지만, 응답을 위해 다시 생성)
        String accessToken = jwtTokenProvider.createAccessToken(
                loginResponse.getUserCode(),
                loginResponse.getRoleId()
        );

        // Refresh Token 생성 (이미 DB에 저장됨)
        String refreshToken = jwtTokenProvider.createRefreshToken(loginResponse.getUserCode());

        // Access Token을 Response Header에 추가
        response.setHeader("Authorization", "Bearer " + accessToken);

        // Refresh Token을 Cookie에 추가 (7일 만료)
        Cookie refreshTokenCookie = new Cookie("refreshToken", refreshToken);
        refreshTokenCookie.setHttpOnly(true);
        refreshTokenCookie.setSecure(false); // HTTPS 환경에서는 true로 설정
        refreshTokenCookie.setPath("/");
        refreshTokenCookie.setMaxAge(7 * 24 * 60 * 60); // 7일

        response.addCookie(refreshTokenCookie);

        log.info("로그인 성공: userCode={}", loginResponse.getUserCode());
        return ResponseEntity.ok(loginResponse);
    }

    /**
     * Refresh Token으로 Access Token 재발급
     */
    @PostMapping("/refresh")
    public ResponseEntity<String> refresh(
            @CookieValue(value = "refreshToken", required = false) String refreshToken,
            HttpServletResponse response) {

        log.info("Access Token 재발급 요청");

        if (refreshToken == null || refreshToken.isEmpty()) {
            throw new IllegalArgumentException("Refresh Token이 없습니다");
        }

        // Access Token 재발급
        String newAccessToken = authService.refreshAccessToken(refreshToken);

        // Access Token을 Response Header에 추가
        response.setHeader("Authorization", "Bearer " + newAccessToken);

        log.info("Access Token 재발급 완료");
        return ResponseEntity.ok("Access Token이 재발급되었습니다");
    }

    /**
     * 로그아웃
     */
    @PostMapping("/logout")
    public ResponseEntity<String> logout(
            @RequestParam String userCode,
            HttpServletResponse response) {

        log.info("로그아웃 요청: userCode={}", userCode);

        // 로그아웃 처리
        authService.logout(userCode);

        // Refresh Token Cookie 삭제
        Cookie refreshTokenCookie = new Cookie("refreshToken", null);
        refreshTokenCookie.setHttpOnly(true);
        refreshTokenCookie.setPath("/");
        refreshTokenCookie.setMaxAge(0); // 즉시 만료

        response.addCookie(refreshTokenCookie);

        log.info("로그아웃 완료: userCode={}", userCode);
        return ResponseEntity.ok("로그아웃되었습니다");
    }
}
