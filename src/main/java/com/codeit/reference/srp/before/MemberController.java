package com.codeit.reference.srp.before;

import com.codeit.reference.member.Member;
import com.codeit.reference.member.MemberDto;
import com.codeit.reference.member.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

// 고치기 전: Controller 하나가 비즈니스 로직, 데이터 저장, 응답을 모두 처리합니다.
@RestController("beforeMemberController")
public class MemberController {

    @Autowired private MemberRepository repository;

    @PostMapping("/before/members")
    public ResponseEntity<?> register(@RequestBody MemberDto dto) {
        Member member = new Member(dto.getName());   // 비즈니스 로직
        repository.save(member);                     // 데이터 저장
        return ResponseEntity.ok("saved");           // 응답
    }
}
