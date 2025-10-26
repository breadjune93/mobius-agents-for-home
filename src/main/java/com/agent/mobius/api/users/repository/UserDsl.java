package com.agent.mobius.api.users.repository;

import com.agent.mobius.common.domain.QUser;
import com.agent.mobius.common.domain.User;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class UserDsl {
    private final JPAQueryFactory queryFactory;

}
