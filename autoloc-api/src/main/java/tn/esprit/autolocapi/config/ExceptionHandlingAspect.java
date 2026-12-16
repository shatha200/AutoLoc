package tn.esprit.autolocapi.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class ExceptionHandlingAspect {

    @AfterThrowing(pointcut = "execution(* tn.esprit.autolocapi.service..*.*(..))",
            throwing = "ex")
    public void logException(JoinPoint joinPoint, Throwable ex) {
        log.error("[ERREUR] {}() a leve {} : {}",
                joinPoint.getSignature().getName(),
                ex.getClass().getSimpleName(), ex.getMessage());
    }
}