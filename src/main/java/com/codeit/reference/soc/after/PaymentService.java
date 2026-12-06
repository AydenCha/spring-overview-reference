package com.codeit.reference.soc.after;

import com.codeit.reference.soc.User;
import org.springframework.stereotype.Service;

// 고친 후: 결제 처리만 남았습니다. 권한 확인은 SecurityAspect가 합니다.
// 교안의 @Transactional은 데이터베이스를 연결한 뒤에 사용하므로 이 예제에는 붙이지 않았습니다.
@Service
public class PaymentService {

    public void pay(User user) {
        System.out.println(user.getName() + "의 결제를 처리합니다.");
    }
}
