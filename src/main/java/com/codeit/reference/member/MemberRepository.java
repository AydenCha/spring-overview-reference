package com.codeit.reference.member;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

// 데이터베이스 대신 List에 저장하는 저장소
@Repository
public class MemberRepository {

    private final List<Member> members = new ArrayList<>();

    public void save(Member member) {
        members.add(member);
    }

    public List<Member> findAll() {
        return members;
    }
}
