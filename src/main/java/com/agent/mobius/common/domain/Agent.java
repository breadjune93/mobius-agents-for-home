package com.agent.mobius.common.domain;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "agents")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
@EntityListeners(AuditingEntityListener.class)
public class Agent {

    @Id
    @Column(name = "id", nullable = false)
    private String id;

    @Column(name = "name", length = 50, nullable = false)
    private String name;

    @Column(name = "is_active", nullable = false)
    @Builder.Default
    private Boolean isActive = true;

    @Column(name = "class", length = 50, nullable = false)
    private String agentClass;

    @Column(name = "sub_class", length = 50)
    private String subClass;

    @Column(name = "assistant", length = 50, nullable = false)
    @Builder.Default
    private String assistant = "anthropic";

    @Column(name = "model", length = 255, nullable = false)
    @Builder.Default
    private String model = "claude-sonnet-4-5";

    @Column(name = "instructions", nullable = false, columnDefinition = "TEXT")
    private String instructions;

    @Column(name = "description", length = 255)
    private String description;

    @Column(name = "max_turns")
    @Builder.Default
    private Integer maxTurns = 50;

    @Column(name = "temperature", precision = 3, scale = 2)
    @Builder.Default
    private BigDecimal temperature = new BigDecimal("1.0");

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "allowed_tools", columnDefinition = "jsonb")
    private List<String> allowedTools;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "disallowed_tools", columnDefinition = "jsonb")
    private List<String> disallowedTools;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "mcp_servers", columnDefinition = "jsonb")
    private Object mcpServers;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}
