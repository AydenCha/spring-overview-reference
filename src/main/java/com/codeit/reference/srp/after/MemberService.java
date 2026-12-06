package com.codeit.reference.srp.after;

import com.codeit.reference.member.Member;
import com.codeit.reference.member.MemberDto;
import com.codeit.reference.member.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MemberService {

    @Autowired private MemberRepository repository;

    public void register(MemberDto dto) {
        Member member = new Member(dto.getName());
        repository.save(member);
    }
}
