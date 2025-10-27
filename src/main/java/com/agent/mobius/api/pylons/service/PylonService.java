package com.agent.mobius.api.pylons.service;

import com.agent.mobius.api.pylons.dto.PylonDto;
import com.agent.mobius.api.pylons.repository.PylonRepository;
import com.agent.mobius.common.domain.Pylon;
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
public class PylonService {

    private final PylonRepository pylonRepository;

    /** 전체 파일론 목록 조회 */
    public List<PylonDto.Response> getPylons() {
        return pylonRepository.findAll().stream()
                .map(PylonDto.Response::from)
                .collect(Collectors.toList());
    }

    /** 파일론 조회 */
    public PylonDto.Response getPylon(Integer id) {
        Pylon pylon = pylonRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("파일론을 찾을 수 없습니다: " + id));
        return PylonDto.Response.from(pylon);
    }

    /** 소유자별 파일론 목록 조회 */
    public List<PylonDto.Response> getPylonsByOwner(String owner) {
        return pylonRepository.findByOwner(owner).stream()
                .map(PylonDto.Response::from)
                .collect(Collectors.toList());
    }

    /** 목표별 파일론 목록 조회 */
    public List<PylonDto.Response> getPylonsByGoal(String goal) {
        return pylonRepository.findByGoal(goal).stream()
                .map(PylonDto.Response::from)
                .collect(Collectors.toList());
    }

    /** 제목으로 파일론 검색 */
    public List<PylonDto.Response> searchPylonsByTitle(String title) {
        return pylonRepository.findByTitleContaining(title).stream()
                .map(PylonDto.Response::from)
                .collect(Collectors.toList());
    }

    /** 파일론 생성 */
    @Transactional
    public PylonDto.Response createPylon(PylonDto.Create request) {
        Pylon pylon = Pylon.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .goal(request.getGoal() != null ? request.getGoal() : "normal")
                .imageUrl(request.getImageUrl())
                .owner(request.getOwner())
                .userCount(request.getUserCount() != null ? request.getUserCount() : 1)
                .agentCount(request.getAgentCount() != null ? request.getAgentCount() : 0)
                .build();

        Pylon savedPylon = pylonRepository.save(pylon);
        return PylonDto.Response.from(savedPylon);
    }

    /** 파일론 정보 수정 */
    @Transactional
    public PylonDto.Response updatePylon(Integer id, PylonDto.Update request) {
        Pylon pylon = pylonRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("파일론을 찾을 수 없습니다: " + id));

        if (request.getTitle() != null) {
            pylon.setTitle(request.getTitle());
        }
        if (request.getDescription() != null) {
            pylon.setDescription(request.getDescription());
        }
        if (request.getGoal() != null) {
            pylon.setGoal(request.getGoal());
        }
        if (request.getImageUrl() != null) {
            pylon.setImageUrl(request.getImageUrl());
        }
        if (request.getOwner() != null) {
            pylon.setOwner(request.getOwner());
        }
        if (request.getUserCount() != null) {
            pylon.setUserCount(request.getUserCount());
        }
        if (request.getAgentCount() != null) {
            pylon.setAgentCount(request.getAgentCount());
        }

        return PylonDto.Response.from(pylon);
    }

    /** 파일론 삭제 */
    @Transactional
    public void deletePylon(Integer id) {
        Pylon pylon = pylonRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("파일론을 찾을 수 없습니다: " + id));
        pylonRepository.delete(pylon);
    }
}
