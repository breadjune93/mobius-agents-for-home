package com.agent.mobius.api.pylons.controller;

import com.agent.mobius.api.pylons.dto.PylonDto;
import com.agent.mobius.api.pylons.service.PylonService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/pylons")
@RequiredArgsConstructor
public class PylonController {

    private final PylonService pylonService;

    /** 전체 파일론 목록 조회 */
    @GetMapping
    public ResponseEntity<List<PylonDto.Response>> getPylons(
            @RequestParam(required = false) String owner,
            @RequestParam(required = false) String goal,
            @RequestParam(required = false) String title) {

        List<PylonDto.Response> responses;

        if (owner != null) {
            responses = pylonService.getPylonsByOwner(owner);
        } else if (goal != null) {
            responses = pylonService.getPylonsByGoal(goal);
        } else if (title != null) {
            responses = pylonService.searchPylonsByTitle(title);
        } else {
            responses = pylonService.getPylons();
        }

        return ResponseEntity.ok(responses);
    }

    /** 파일론 조회 (ID) */
    @GetMapping("/{id}")
    public ResponseEntity<PylonDto.Response> getPylon(@PathVariable Integer id) {
        PylonDto.Response response = pylonService.getPylon(id);
        return ResponseEntity.ok(response);
    }

    /** 파일론 생성 */
    @PostMapping
    public ResponseEntity<PylonDto.Response> createPylon(@Valid @RequestBody PylonDto.Create request) {
        PylonDto.Response response = pylonService.createPylon(request);
        return ResponseEntity.ok(response);
    }

    /** 파일론 정보 수정 */
    @PutMapping("/{id}")
    public ResponseEntity<PylonDto.Response> updatePylon(@PathVariable Integer id,
                                                         @Valid @RequestBody PylonDto.Update request) {
        PylonDto.Response response = pylonService.updatePylon(id, request);
        return ResponseEntity.ok(response);
    }

    /** 파일론 삭제 */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePylon(@PathVariable Integer id) {
        pylonService.deletePylon(id);
        return ResponseEntity.noContent().build();
    }
}
