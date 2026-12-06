package com.codeit.reference.member;

// 요청 본문(JSON)의 값을 담는 객체
public class MemberDto {

    private String name;

    public MemberDto() {
    }

    public MemberDto(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
