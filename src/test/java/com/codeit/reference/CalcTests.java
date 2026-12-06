package com.codeit.reference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CalcTests {

    @Test
    void addsTwoNumbers() {
        // assertEquals(기대하는 값, 실제 값): 두 값이 다르면 테스트가 실패합니다.
        assertEquals(3, 1 + 2);
    }
}
