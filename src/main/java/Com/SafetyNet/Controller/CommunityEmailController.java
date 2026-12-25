package Com.SafetyNet.Controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Com.SafetyNet.Service.CommunityEmailService;

/**
 * Contrôleur chargé de gérer les requêtes liées aux adresses e-mail
 * des habitants d'une ville.
 *
 * Il expose l'endpoint GET /communityEmail.
 */
@RestController
public class CommunityEmailController {

    // Logger utilisé pour tracer les requêtes et les traitements.
    private static final Logger logger =
            LoggerFactory.getLogger(CommunityEmailController.class);

    private final CommunityEmailService communityEmailService;

    /**
     * Initialise le contrôleur avec le service des adresses e-mail.
     *
     * @param communityEmailService service chargé de récupérer les e-mails
     */
    public CommunityEmailController(
            CommunityEmailService communityEmailService) {
        this.communityEmailService = communityEmailService;
    }

    /**
     * Récupère les adresses e-mail des habitants d'une ville.
     *
     * @param city ville recherchée
     * @return liste des adresses e-mail sans doublons
     */
    @GetMapping("/communityEmail")
    public List<String> getCommunityEmail(@RequestParam String city) {

        // INFO : réception de la requête.
        logger.info("Requête reçue : GET /communityEmail?city={}", city);

        try {
            // DEBUG : début de la recherche des adresses e-mail.
            logger.debug("Recherche des adresses e-mail des habitants de {}",
                    city);

            List<String> response =
                    communityEmailService.getEmailsParVille(city);

            // DEBUG : nombre d'adresses e-mail récupérées.
            logger.debug("{} adresse(s) e-mail trouvée(s) pour la ville {}",
                    response.size(), city);

            // INFO : traitement terminé avec succès.
            logger.info("Réponse envoyée avec succès pour la ville {}",
                    city);

            return response;

        } catch (RuntimeException e) {

            // ERROR : erreur survenue pendant le traitement.
            logger.error("Erreur lors du traitement de GET /communityEmail pour la ville {}",
                    city, e);

            // Transmission de l'exception à Spring.
            throw e;
        }
    }
}