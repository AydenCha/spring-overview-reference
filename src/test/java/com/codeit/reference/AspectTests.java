package com.codeit.reference;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.codeit.reference.dry.after.OrderService;
import com.codeit.reference.soc.User;
import com.codeit.reference.soc.after.PaymentService;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

// 통합 테스트: Spring 컨테이너를 실제로 생성해서 Aspect가 적용되는지 확인합니다.
@SpringBootTest
class AspectTests {

    @Autowired private OrderService orderService;
    @Autowired private PaymentService paymentService;

    @Test
    void loggingAspectRunsBeforeOrderService() {
        // 실행하면 콘솔에 "[LOG] createOrder called"가 "주문을 생성합니다."보다 먼저 출력됩니다.
        orderService.createOrder();
        orderService.cancelOrder();
    }

    @Test
    void userWithPermissionCanPay() {
        paymentService.pay(new User("kim", Set.of("PAY")));
    }

    @Test
    void userWithoutPermissionCannotPay() {
        assertThatThrownBy(() -> paymentService.pay(new User("lee", Set.of())))
                .isInstanceOf(SecurityException.class);
    }
}
