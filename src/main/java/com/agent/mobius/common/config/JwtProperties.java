package com.agent.mobius.common.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "jwt")
public class JwtProperties {
    private String secret = "Multi-agent-Organization-for-Building-Intelligent-Unified-Solutions-by-june";
    private Long accessTokenExpiration = 3600000L; // 1시간 (밀리초)
    private Long refreshTokenExpiration = 604800000L; // 7일 (밀리초)
}
