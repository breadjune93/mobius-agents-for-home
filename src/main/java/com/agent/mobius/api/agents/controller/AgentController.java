package com.agent.mobius.api.agents.controller;

import com.agent.mobius.api.agents.dto.AgentDto;
import com.agent.mobius.api.agents.service.AgentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/agents")
@RequiredArgsConstructor
public class AgentController {

    private final AgentService agentService;

    /** 전체 에이전트 목록 조회 */
    @GetMapping
    public ResponseEntity<List<AgentDto.Response>> getAgents(
            @RequestParam(required = false) String agentClass,
            @RequestParam(required = false) Boolean isActive) {

        List<AgentDto.Response> responses;

        if (agentClass != null) {
            responses = agentService.getAgentsByClass(agentClass);
        } else if (isActive != null) {
            responses = agentService.getAgentsByActiveStatus(isActive);
        } else {
            responses = agentService.getAgents();
        }

        return ResponseEntity.ok(responses);
    }

    /** 에이전트 조회 (ID) */
    @GetMapping("/{id}")
    public ResponseEntity<AgentDto.Response> getAgent(@PathVariable String id) {
        AgentDto.Response response = agentService.getAgent(id);
        return ResponseEntity.ok(response);
    }

    /** 에이전트 생성 */
    @PostMapping
    public ResponseEntity<AgentDto.Response> createAgent(@Valid @RequestBody AgentDto.Create request) {
        AgentDto.Response response = agentService.createAgent(request);
        return ResponseEntity.ok(response);
    }

    /** 에이전트 정보 수정 */
    @PutMapping("/{id}")
    public ResponseEntity<AgentDto.Response> updateAgent(@PathVariable String id,
                                                         @Valid @RequestBody AgentDto.Update request) {
        AgentDto.Response response = agentService.updateAgent(id, request);
        return ResponseEntity.ok(response);
    }

    /** 에이전트 삭제 */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAgent(@PathVariable String id) {
        agentService.deleteAgent(id);
        return ResponseEntity.noContent().build();
    }
}
