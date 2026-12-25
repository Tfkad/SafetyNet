package Com.SafetyNet.Controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Com.SafetyNet.DTO.PersonInfoDTO;
import Com.SafetyNet.Service.PersonInfoService;

/**
 * Contrôleur chargé de gérer les requêtes liées aux informations personnelles.
 *
 * Il expose l'endpoint GET /personInfo.
 */
@RestController
public class PersonInfoController {

    // Logger utilisé pour tracer les requêtes et les traitements.
    private static final Logger logger =
            LoggerFactory.getLogger(PersonInfoController.class);

    private final PersonInfoService personInfoService;

    /**
     * Initialise le contrôleur avec le service des informations personnelles.
     *
     * @param personInfoService service chargé du traitement des informations
     */
    public PersonInfoController(PersonInfoService personInfoService) {
        this.personInfoService = personInfoService;
    }

    /**
     * Recherche les informations personnelles et médicales
     * de tous les habitants portant le nom indiqué.
     *
     * @param lastName nom de famille recherché
     * @return liste des informations des personnes correspondantes
     */
    @GetMapping("/personInfo")
    public ResponseEntity<List<PersonInfoDTO>> getPersonInfo(
            @RequestParam String lastName) {

        // INFO : réception de la requête.
        logger.info("Requête reçue : GET /personInfo?lastName={}", lastName);

        try {
            // DEBUG : début de la recherche des personnes.
            logger.debug("Recherche des informations personnelles et médicales pour le nom {}",
                    lastName);

            List<PersonInfoDTO> persons =
                    personInfoService.getPersonInfo(lastName);

            // DEBUG : nombre de personnes trouvées.
            logger.debug("{} personne(s) trouvée(s) pour le nom {}",
                    persons.size(), lastName);

            // INFO : traitement terminé avec succès.
            logger.info("Réponse envoyée avec succès pour le nom {}",
                    lastName);

            return ResponseEntity.ok(persons);

        } catch (RuntimeException e) {

            // ERROR : erreur survenue pendant le traitement.
            logger.error("Erreur lors du traitement de GET /personInfo pour le nom {}",
                    lastName, e);

            // Transmission de l'exception à Spring.
            throw e;
        }
    }
}