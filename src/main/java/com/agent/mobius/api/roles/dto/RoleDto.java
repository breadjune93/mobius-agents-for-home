package com.agent.mobius.api.roles.dto;

import com.agent.mobius.common.domain.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

public class RoleDto {

    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Create {
        @NotBlank(message = "역할명은 필수입니다")
        @Size(max = 50, message = "역할명은 50자 이내여야 합니다")
        private String roleName;

        @Size(max = 255, message = "설명은 255자 이내여야 합니다")
        private String description;
    }

    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Update {
        @Size(max = 50, message = "역할명은 50자 이내여야 합니다")
        private String roleName;

        @Size(max = 255, message = "설명은 255자 이내여야 합니다")
        private String description;
    }

    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private Integer id;
        private String roleName;
        private String description;

        public static Response from(Role role) {
            return Response.builder()
                    .id(role.getId())
                    .roleName(role.getRoleName())
                    .description(role.getDescription())
                    .build();
        }
    }
}
