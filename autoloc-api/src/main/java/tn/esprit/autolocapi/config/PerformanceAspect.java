package tn.esprit.autolocapi.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class PerformanceAspect {

    @Around("execution(* tn.esprit.autolocapi.service..*.*(..))")
    public Object mesurerTemps(ProceedingJoinPoint pjp) throws Throwable {
        long debut = System.currentTimeMillis();
        try {
            return pjp.proceed();
        } finally {
            long duree = System.currentTimeMillis() - debut;
            log.info("[PERF] {}() : {} ms", pjp.getSignature().getName(), duree);
            if (duree > 1) {
                log.warn("[PERF] methode LENTE : {}() > 1000 ms", pjp.getSignature().getName());
            }
        }
    }
}