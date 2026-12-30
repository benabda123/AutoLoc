package tn.esprit.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/**
 * Aspect de gestion centralisée des exceptions.
 *
 * Intercepte toutes les exceptions levées par les méthodes de service
 * pour les journaliser avec le nom de la méthode concernée.
 * Cet aspect ne rattrape PAS l'exception : elle continue de se propager
 * normalement vers le GlobalExceptionHandler.
 */
@Aspect
@Component
@Slf4j
public class ExceptionHandlingAspect {

    /**
     * @AfterThrowing — s'exécute UNIQUEMENT quand la méthode lève une exception.
     * Le paramètre "exception" est lié à l'exception réelle via l'attribut "throwing".
     */
    @AfterThrowing(
            pointcut  = "execution(* tn.esprit.autoloc.service..*.*(..))",
            throwing  = "exception"
    )
    public void logException(JoinPoint joinPoint, Throwable exception) {
        String methode = joinPoint.getSignature().toShortString();
        log.error("[EXCEPTION] ✗ Exception dans la méthode : {} | Type : {} | Message : {}",
                methode,
                exception.getClass().getSimpleName(),
                exception.getMessage());
    }
}
