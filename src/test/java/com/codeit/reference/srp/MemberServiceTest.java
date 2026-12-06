package com.codeit.reference.srp;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;

import com.codeit.reference.member.Member;
import com.codeit.reference.member.MemberDto;
import com.codeit.reference.member.MemberRepository;
import com.codeit.reference.srp.after.MemberService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

// 단위 테스트: Spring 컨테이너 없이 MemberService만 확인합니다.
@ExtendWith(MockitoExtension.class)
class MemberServiceTest {

    @Mock private MemberRepository memberRepository;       // 가짜 Repository
    @InjectMocks private MemberService memberService;      // 가짜 Repository를 주입받은 테스트 대상

    @Test
    void registerSavesMember() {
        memberService.register(new MemberDto("kim"));

        // 가짜 Repository의 save()가 호출되었는지 확인합니다.
        verify(memberRepository).save(any(Member.class));
    }
}
