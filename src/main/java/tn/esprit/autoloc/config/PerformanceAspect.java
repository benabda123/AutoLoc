package tn.esprit.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/**
 * Aspect de mesure de performance.
 *
 * Encadre chaque méthode de service avec @Around pour mesurer
 * son temps d'exécution en millisecondes.
 * Un avertissement (log.warn) est émis si la durée dépasse 1000 ms.
 */
@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    // Seuil en millisecondes au-delà duquel on considère la méthode comme lente
    private static final long SEUIL_MS = 1000L;

    /**
     * @Around — enveloppe complètement la méthode.
     * On mesure le temps avant et après l'appel à proceed(),
     * puis on retourne le résultat original sans le modifier.
     */
    @Around("execution(* tn.esprit.autoloc.service..*.*(..))")
    public Object mesurerPerformance(ProceedingJoinPoint joinPoint) throws Throwable {
        String methode = joinPoint.getSignature().toShortString();

        // Enregistrer l'heure de départ (en ms)
        long debut = System.currentTimeMillis();

        // Exécuter la méthode réelle du service
        Object resultat = joinPoint.proceed();

        // Calculer la durée d'exécution
        long duree = System.currentTimeMillis() - debut;

        if (duree > SEUIL_MS) {
            // La méthode a pris trop de temps → avertissement
            log.warn("[PERFORMANCE] ⚠ Méthode LENTE : {} | Durée : {} ms (seuil : {} ms)",
                    methode, duree, SEUIL_MS);
        } else {
            // Durée acceptable → simple info
            log.info("[PERFORMANCE] Méthode : {} | Durée : {} ms", methode, duree);
        }

        // Retourner le résultat de la méthode (obligatoire avec @Around)
        return resultat;
    }
}
