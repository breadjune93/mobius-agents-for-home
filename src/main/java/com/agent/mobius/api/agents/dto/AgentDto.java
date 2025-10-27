package com.agent.mobius.api.agents.dto;

import com.agent.mobius.common.domain.Agent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class AgentDto {

    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Create {
        @NotBlank(message = "에이전트 ID는 필수입니다")
        @Size(max = 255, message = "에이전트 ID는 255자 이내여야 합니다")
        private String id;

        @NotBlank(message = "에이전트 이름은 필수입니다")
        @Size(max = 50, message = "에이전트 이름은 50자 이내여야 합니다")
        private String name;

        private Boolean isActive;

        @NotBlank(message = "클래스는 필수입니다")
        @Size(max = 50, message = "클래스는 50자 이내여야 합니다")
        private String agentClass;

        @Size(max = 50, message = "서브클래스는 50자 이내여야 합니다")
        private String subClass;

        @Size(max = 50, message = "어시스턴트는 50자 이내여야 합니다")
        private String assistant;

        @Size(max = 255, message = "모델은 255자 이내여야 합니다")
        private String model;

        @NotBlank(message = "지시사항은 필수입니다")
        private String instructions;

        @Size(max = 255, message = "설명은 255자 이내여야 합니다")
        private String description;

        private Integer maxTurns;
        private BigDecimal temperature;
        private List<String> allowedTools;
        private List<String> disallowedTools;
        private Object mcpServers;
    }

    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Update {
        @Size(max = 50, message = "에이전트 이름은 50자 이내여야 합니다")
        private String name;

        private Boolean isActive;

        @Size(max = 50, message = "클래스는 50자 이내여야 합니다")
        private String agentClass;

        @Size(max = 50, message = "서브클래스는 50자 이내여야 합니다")
        private String subClass;

        @Size(max = 50, message = "어시스턴트는 50자 이내여야 합니다")
        private String assistant;

        @Size(max = 255, message = "모델은 255자 이내여야 합니다")
        private String model;

        private String instructions;

        @Size(max = 255, message = "설명은 255자 이내여야 합니다")
        private String description;

        private Integer maxTurns;
        private BigDecimal temperature;
        private List<String> allowedTools;
        private List<String> disallowedTools;
        private Object mcpServers;
    }

    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private String id;
        private String name;
        private Boolean isActive;
        private String agentClass;
        private String subClass;
        private String assistant;
        private String model;
        private String instructions;
        private String description;
        private Integer maxTurns;
        private BigDecimal temperature;
        private List<String> allowedTools;
        private List<String> disallowedTools;
        private Object mcpServers;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public static Response from(Agent agent) {
            return Response.builder()
                    .id(agent.getId())
                    .name(agent.getName())
                    .isActive(agent.getIsActive())
                    .agentClass(agent.getAgentClass())
                    .subClass(agent.getSubClass())
                    .assistant(agent.getAssistant())
                    .model(agent.getModel())
                    .instructions(agent.getInstructions())
                    .description(agent.getDescription())
                    .maxTurns(agent.getMaxTurns())
                    .temperature(agent.getTemperature())
                    .allowedTools(agent.getAllowedTools())
                    .disallowedTools(agent.getDisallowedTools())
                    .mcpServers(agent.getMcpServers())
                    .createdAt(agent.getCreatedAt())
                    .updatedAt(agent.getUpdatedAt())
                    .build();
        }
    }
}
