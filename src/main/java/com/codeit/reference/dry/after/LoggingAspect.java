package com.codeit.reference.dry.after;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    // dry.after 패키지의 OrderService에 있는 모든 메서드가 실행되기 전에 이 메서드를 먼저 실행
    @Before("execution(* com.codeit.reference.dry.after.OrderService.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        System.out.println("[LOG] " + joinPoint.getSignature().getName() + " called");
    }
}
