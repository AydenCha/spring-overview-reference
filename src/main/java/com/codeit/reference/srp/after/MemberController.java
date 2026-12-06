package com.codeit.reference.srp.after;

import com.codeit.reference.member.MemberDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

// 고친 후: Controller는 요청을 받고 응답하는 일만 합니다.
@RestController
public class MemberController {

    @Autowired private MemberService service;

    @PostMapping("/members")
    public ResponseEntity<?> register(@RequestBody MemberDto dto) {
        service.register(dto);                       // 처리는 Service에 맡김
        return ResponseEntity.ok("saved");
    }
}
