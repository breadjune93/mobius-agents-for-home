package com.agent.mobius.common.domain;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(name = "pylons")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
@EntityListeners(AuditingEntityListener.class)
public class Pylon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "title", length = 100, nullable = false)
    private String title;

    @Column(name = "description", length = 255, nullable = false)
    private String description;

    @Column(name = "goal", length = 50, nullable = false)
    @Builder.Default
    private String goal = "normal";

    @Column(name = "image_url", length = 255, nullable = false)
    private String imageUrl;

    @Column(name = "owner", length = 50, nullable = false)
    private String owner;

    @Column(name = "user_count", nullable = false)
    @Builder.Default
    private Integer userCount = 1;

    @Column(name = "agent_count", nullable = false)
    @Builder.Default
    private Integer agentCount = 0;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
}
