package com.codeit.reference.dry.after;

import org.springframework.stereotype.Service;

// 고친 후: 핵심 로직만 남았습니다. 로그는 LoggingAspect가 출력합니다.
@Service
public class OrderService {

    public void createOrder() {
        System.out.println("주문을 생성합니다.");
    }

    public void cancelOrder() {
        System.out.println("주문을 취소합니다.");
    }
}
