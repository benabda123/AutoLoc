package tn.esprit.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

/**
 * Aspect de journalisation (logging).
 *
 * Intercepte toutes les méthodes de la couche service pour :
 *  - logger l'entrée dans la méthode avec ses paramètres (@Before)
 *  - logger la sortie de la méthode (@After)
 *  - logger la valeur retournée par la méthode (@AfterReturning)
 */
@Aspect
@Component
@Slf4j
public class LoggingAspect {

    // Pointcut : toutes les méthodes de tous les services (et sous-packages)
    private static final String SERVICE_POINTCUT =
            "execution(* tn.esprit.autoloc.service..*.*(..))";

    /**
     * @Before — s'exécute AVANT la méthode du service.
     * Affiche le nom complet de la méthode et la liste de ses paramètres.
     */
    @Before(SERVICE_POINTCUT)
    public void logAvantMethode(JoinPoint joinPoint) {
        String methode   = joinPoint.getSignature().toShortString();
        String parametres = Arrays.toString(joinPoint.getArgs());
        log.info("[LOGGING] >> Appel de la méthode : {} | Paramètres : {}", methode, parametres);
    }

    /**
     * @After — s'exécute APRÈS la méthode (qu'elle réussisse ou échoue).
     * Indique simplement que la méthode s'est terminée.
     */
    @After(SERVICE_POINTCUT)
    public void logApresMethode(JoinPoint joinPoint) {
        String methode = joinPoint.getSignature().toShortString();
        log.info("[LOGGING] << Fin de la méthode : {}", methode);
    }

    /**
     * @AfterReturning — s'exécute UNIQUEMENT si la méthode se termine sans exception.
     * Affiche la valeur retournée par la méthode.
     */
    @AfterReturning(pointcut = SERVICE_POINTCUT, returning = "resultat")
    public void logValeurRetournee(JoinPoint joinPoint, Object resultat) {
        String methode = joinPoint.getSignature().toShortString();
        log.info("[LOGGING] -- Valeur retournée par {} : {}", methode, resultat);
    }
}
