package Com.SafetyNet.Controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Com.SafetyNet.DTO.FireAlertDTO;
import Com.SafetyNet.Service.FireAlertService;

/**
 * Contrôleur chargé de gérer les requêtes liées aux alertes incendie.
 *
 * Il expose l'endpoint GET /fire permettant de récupérer
 * les habitants et leurs informations médicales à une adresse.
 */
@RestController
public class FireAlertController {

    // Logger utilisé pour tracer les requêtes et les traitements.
    private static final Logger logger =
            LoggerFactory.getLogger(FireAlertController.class);

    private final FireAlertService fireAlertService;

    /**
     * Initialise le contrôleur avec le service des alertes incendie.
     *
     * @param fireAlertService service chargé du traitement des alertes
     */
    public FireAlertController(FireAlertService fireAlertService) {
        this.fireAlertService = fireAlertService;
    }

    /**
     * Récupère les habitants et leurs informations médicales à une adresse.
     *
     * @param address adresse concernée
     * @return informations des habitants et numéro de caserne
     */
    @GetMapping("/fire")
    public FireAlertDTO getFireAlert(@RequestParam String address) {

        // INFO : réception de la requête.
        logger.info("Requête reçue : GET /fire?address={}", address);

        try {
            // DEBUG : début de la recherche des informations incendie.
            logger.debug("Recherche des habitants et de leurs informations médicales à l'adresse {}",
                    address);

            FireAlertDTO response = fireAlertService.getFireAlert(address);

            // INFO : traitement terminé avec succès.
            logger.info("Réponse envoyée avec succès pour l'adresse {}",
                    address);

            return response;

        } catch (RuntimeException e) {

            // ERROR : erreur survenue pendant le traitement.
            logger.error("Erreur lors du traitement de GET /fire pour l'adresse {}",
                    address, e);

            // Transmission de l'exception à Spring.
            throw e;
        }
    }
}