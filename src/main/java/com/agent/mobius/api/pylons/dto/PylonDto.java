package com.agent.mobius.api.pylons.dto;

import com.agent.mobius.common.domain.Pylon;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

public class PylonDto {

    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Create {
        @NotBlank(message = "제목은 필수입니다")
        @Size(max = 100, message = "제목은 100자 이내여야 합니다")
        private String title;

        @NotBlank(message = "설명은 필수입니다")
        @Size(max = 255, message = "설명은 255자 이내여야 합니다")
        private String description;

        @Size(max = 50, message = "목표는 50자 이내여야 합니다")
        private String goal;

        @NotBlank(message = "이미지 URL은 필수입니다")
        @Size(max = 255, message = "이미지 URL은 255자 이내여야 합니다")
        private String imageUrl;

        @NotBlank(message = "소유자는 필수입니다")
        @Size(max = 50, message = "소유자는 50자 이내여야 합니다")
        private String owner;

        private Integer userCount;
        private Integer agentCount;
    }

    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Update {
        @Size(max = 100, message = "제목은 100자 이내여야 합니다")
        private String title;

        @Size(max = 255, message = "설명은 255자 이내여야 합니다")
        private String description;

        @Size(max = 50, message = "목표는 50자 이내여야 합니다")
        private String goal;

        @Size(max = 255, message = "이미지 URL은 255자 이내여야 합니다")
        private String imageUrl;

        @Size(max = 50, message = "소유자는 50자 이내여야 합니다")
        private String owner;

        private Integer userCount;
        private Integer agentCount;
    }

    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private Integer id;
        private String title;
        private String description;
        private String goal;
        private String imageUrl;
        private String owner;
        private Integer userCount;
        private Integer agentCount;
        private LocalDateTime createdAt;

        public static Response from(Pylon pylon) {
            return Response.builder()
                    .id(pylon.getId())
                    .title(pylon.getTitle())
                    .description(pylon.getDescription())
                    .goal(pylon.getGoal())
                    .imageUrl(pylon.getImageUrl())
                    .owner(pylon.getOwner())
                    .userCount(pylon.getUserCount())
                    .agentCount(pylon.getAgentCount())
                    .createdAt(pylon.getCreatedAt())
                    .build();
        }
    }
}
