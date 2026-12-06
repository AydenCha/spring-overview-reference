package com.codeit.reference.dry.before;

// 고치기 전: 로그 출력 코드가 메서드마다 반복됩니다.
public class OrderService {

    public void createOrder() {
        System.out.println("[LOG] createOrder called");   // 로그 출력
        System.out.println("주문을 생성합니다.");           // 핵심 로직
    }

    public void cancelOrder() {
        System.out.println("[LOG] cancelOrder called");   // 같은 코드가 반복됨
        System.out.println("주문을 취소합니다.");           // 핵심 로직
    }
}
