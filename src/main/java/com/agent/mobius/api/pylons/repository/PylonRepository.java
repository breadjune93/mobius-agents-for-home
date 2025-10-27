package com.agent.mobius.api.pylons.repository;

import com.agent.mobius.common.domain.Pylon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PylonRepository extends JpaRepository<Pylon, Integer> {
    /** 소유자별 파일론 조회 */
    List<Pylon> findByOwner(String owner);

    /** 목표별 파일론 조회 */
    List<Pylon> findByGoal(String goal);

    /** 제목으로 검색 (부분 일치) */
    List<Pylon> findByTitleContaining(String title);
}
