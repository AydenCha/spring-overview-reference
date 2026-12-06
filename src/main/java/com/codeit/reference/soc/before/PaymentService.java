package com.codeit.reference.soc.before;

import com.codeit.reference.soc.User;

// 고치기 전: 권한 확인, 트랜잭션, 결제 처리가 한 메서드에 섞여 있습니다.
public class PaymentService {

    public void pay(User user) {
        if (!user.hasPermission("PAY")) throw new SecurityException();   // 권한 확인
        try {
            beginTransaction();                                          // 트랜잭션 시작
            System.out.println(user.getName() + "의 결제를 처리합니다.");   // 결제 처리
            commitTransaction();                                         // 트랜잭션 종료
        } catch (Exception e) {
            rollbackTransaction();
        }
    }

    // 트랜잭션을 흉내 낸 메서드입니다. 실제 데이터베이스는 사용하지 않습니다.
    private void beginTransaction() { System.out.println("트랜잭션 시작"); }
    private void commitTransaction() { System.out.println("트랜잭션 커밋"); }
    private void rollbackTransaction() { System.out.println("트랜잭션 롤백"); }
}
