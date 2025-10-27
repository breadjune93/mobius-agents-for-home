package com.agent.mobius.api.agents.repository;

import com.agent.mobius.common.domain.Agent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AgentRepository extends JpaRepository<Agent, String> {
    /** 클래스별 에이전트 조회 */
    List<Agent> findByAgentClass(String agentClass);

    /** 활성 상태별 에이전트 조회 */
    List<Agent> findByIsActive(Boolean isActive);
}
