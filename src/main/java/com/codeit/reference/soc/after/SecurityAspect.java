package com.codeit.reference.soc.after;

import com.codeit.reference.soc.User;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    @Before("execution(* com.codeit.reference.soc.after.PaymentService.pay(..))")
    public void checkPermission(JoinPoint jp) {
        // 권한 확인
        User user = (User) jp.getArgs()[0];
        if (!user.hasPermission("PAY")) throw new SecurityException();
    }
}
