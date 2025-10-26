package com.agent.mobius.api.users.dto;

import com.agent.mobius.common.domain.User;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

public class UserDto {

    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Update {
        @Size(max = 255, message = "유저코드는 255자 이내여야 합니다")
        private String userCode;
        private Integer roleId;
        private Boolean isActive;
        private String refreshToken;
    }

    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private String id;
        private Integer roleId;
        private Boolean isActive;
        private String username;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public static Response from(User user) {
            return Response.builder()
                    .id(user.getUserCode())
                    .roleId(user.getRoleId())
                    .isActive(user.getIsActive())
                    .username(user.getUsername())
                    .createdAt(user.getCreatedAt())
                    .updatedAt(user.getUpdatedAt())
                    .build();
        }
    }
}
