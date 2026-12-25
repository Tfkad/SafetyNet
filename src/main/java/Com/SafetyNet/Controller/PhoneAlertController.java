package Com.SafetyNet.Controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Com.SafetyNet.Service.PhoneAlertService;

/**
 * Contrôleur chargé de gérer les alertes téléphoniques.
 *
 * Il expose l'endpoint /phoneAlert permettant de récupérer
 * les numéros de téléphone des habitants desservis
 * par une caserne.
 */
@RestController
public class PhoneAlertController {

    // Logger utilisé pour tracer les requêtes et les traitements.
    private static final Logger logger =
            LoggerFactory.getLogger(PhoneAlertController.class);

    private final PhoneAlertService phoneAlertService;

    /**
     * Initialise le contrôleur avec le service des alertes téléphoniques.
     *
     * @param phoneAlertService service chargé des alertes téléphoniques
     */
    public PhoneAlertController(PhoneAlertService phoneAlertService) {
        this.phoneAlertService = phoneAlertService;
    }

    /**
     * Récupère les numéros de téléphone des habitants
     * desservis par une caserne.
     *
     * @param firestation numéro de la caserne
     * @return liste des numéros de téléphone
     */
    @GetMapping("/phoneAlert")
    public List<String> getPhoneAlert(
            @RequestParam String firestation) {

        // INFO : réception de la requête.
        logger.info("Requête reçue : GET /phoneAlert?firestation={}",
                firestation);

        try {
            // DEBUG : début de la recherche des numéros.
            logger.debug("Recherche des téléphones pour la caserne {}",
                    firestation);

            List<String> response =
                    phoneAlertService.getTelephonesParCaserne(firestation);

            // DEBUG : nombre de numéros récupérés.
            logger.debug("{} numéro(s) de téléphone trouvé(s)",
                    response.size());

            // INFO : traitement terminé avec succès.
            logger.info("Réponse envoyée avec succès pour la caserne {}",
                    firestation);

            return response;

        } catch (RuntimeException e) {

            // ERROR : erreur survenue pendant le traitement.
            logger.error("Erreur lors du traitement de GET /phoneAlert pour la caserne {}",
                    firestation, e);

            // Transmission de l'exception à Spring.
            throw e;
        }
    }
}