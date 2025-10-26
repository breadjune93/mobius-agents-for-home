package com.agent.mobius.api.users.repository;

import com.agent.mobius.common.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
    /** 사용자명 존재 여부 확인 */
    boolean existsByUsername(String username);

    /** ID 존재 여부 확인 */
    boolean existsById(String id);
}
