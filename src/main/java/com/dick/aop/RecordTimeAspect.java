package com.dick.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class RecordTimeAspect {

    /**
     * 记录所有方法的耗时
     * 这里的切点是：com.dick 包及其子包下的所有方法
     */
    @Around("execution(* com.dick..*(..))")
    public Object recordTime(ProceedingJoinPoint joinPoint) throws Throwable {
        // 1, 记录方法开始时间
        long start = System.currentTimeMillis();

        // 2, 执行原始的方法
        Object result = joinPoint.proceed();

        // 3, 记录方法结束时间，计算耗时
        long end = System.currentTimeMillis();
        long cost = end - start;

        String methodName = joinPoint.getSignature().toShortString();
        log.info("方法 {} 耗时 {} ms", methodName, cost);

        return result;
    }
}
