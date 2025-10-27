package com.agent.mobius.api.agents.service;

import com.agent.mobius.api.agents.dto.AgentDto;
import com.agent.mobius.api.agents.repository.AgentRepository;
import com.agent.mobius.common.domain.Agent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AgentService {

    private final AgentRepository agentRepository;

    /** 전체 에이전트 목록 조회 */
    public List<AgentDto.Response> getAgents() {
        return agentRepository.findAll().stream()
                .map(AgentDto.Response::from)
                .collect(Collectors.toList());
    }

    /** 에이전트 조회 */
    public AgentDto.Response getAgent(String id) {
        Agent agent = agentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("에이전트를 찾을 수 없습니다: " + id));
        return AgentDto.Response.from(agent);
    }

    /** 클래스별 에이전트 목록 조회 */
    public List<AgentDto.Response> getAgentsByClass(String agentClass) {
        return agentRepository.findByAgentClass(agentClass).stream()
                .map(AgentDto.Response::from)
                .collect(Collectors.toList());
    }

    /** 활성 상태별 에이전트 목록 조회 */
    public List<AgentDto.Response> getAgentsByActiveStatus(Boolean isActive) {
        return agentRepository.findByIsActive(isActive).stream()
                .map(AgentDto.Response::from)
                .collect(Collectors.toList());
    }

    /** 에이전트 생성 */
    @Transactional
    public AgentDto.Response createAgent(AgentDto.Create request) {
        if (agentRepository.existsById(request.getId())) {
            throw new IllegalArgumentException("이미 존재하는 에이전트 ID입니다: " + request.getId());
        }

        Agent agent = Agent.builder()
                .id(request.getId())
                .name(request.getName())
                .isActive(request.getIsActive() != null ? request.getIsActive() : true)
                .agentClass(request.getAgentClass())
                .subClass(request.getSubClass())
                .assistant(request.getAssistant() != null ? request.getAssistant() : "anthropic")
                .model(request.getModel() != null ? request.getModel() : "claude-sonnet-4-5")
                .instructions(request.getInstructions())
                .description(request.getDescription())
                .maxTurns(request.getMaxTurns() != null ? request.getMaxTurns() : 50)
                .temperature(request.getTemperature())
                .allowedTools(request.getAllowedTools())
                .disallowedTools(request.getDisallowedTools())
                .mcpServers(request.getMcpServers())
                .build();

        Agent savedAgent = agentRepository.save(agent);
        return AgentDto.Response.from(savedAgent);
    }

    /** 에이전트 정보 수정 */
    @Transactional
    public AgentDto.Response updateAgent(String id, AgentDto.Update request) {
        Agent agent = agentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("에이전트를 찾을 수 없습니다: " + id));

        if (request.getName() != null) {
            agent.setName(request.getName());
        }
        if (request.getIsActive() != null) {
            agent.setIsActive(request.getIsActive());
        }
        if (request.getAgentClass() != null) {
            agent.setAgentClass(request.getAgentClass());
        }
        if (request.getSubClass() != null) {
            agent.setSubClass(request.getSubClass());
        }
        if (request.getAssistant() != null) {
            agent.setAssistant(request.getAssistant());
        }
        if (request.getModel() != null) {
            agent.setModel(request.getModel());
        }
        if (request.getInstructions() != null) {
            agent.setInstructions(request.getInstructions());
        }
        if (request.getDescription() != null) {
            agent.setDescription(request.getDescription());
        }
        if (request.getMaxTurns() != null) {
            agent.setMaxTurns(request.getMaxTurns());
        }
        if (request.getTemperature() != null) {
            agent.setTemperature(request.getTemperature());
        }
        if (request.getAllowedTools() != null) {
            agent.setAllowedTools(request.getAllowedTools());
        }
        if (request.getDisallowedTools() != null) {
            agent.setDisallowedTools(request.getDisallowedTools());
        }
        if (request.getMcpServers() != null) {
            agent.setMcpServers(request.getMcpServers());
        }

        return AgentDto.Response.from(agent);
    }

    /** 에이전트 삭제 */
    @Transactional
    public void deleteAgent(String id) {
        Agent agent = agentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("에이전트를 찾을 수 없습니다: " + id));
        agentRepository.delete(agent);
    }
}
