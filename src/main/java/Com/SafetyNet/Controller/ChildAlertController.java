package Com.SafetyNet.Controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Com.SafetyNet.DTO.ChildAlertDTO;
import Com.SafetyNet.Model.Person;
import Com.SafetyNet.Service.ChildAlertService;

/**
 * Contrôleur chargé de gérer les alertes concernant les enfants.
 *
 * Il expose notamment l'endpoint /childAlert qui permet
 * de rechercher les enfants habitant à une adresse donnée
 * ainsi que les autres membres de leur foyer.
 */
@RestController
public class ChildAlertController {

    // Logger utilisé pour tracer les requêtes et les traitements.
    private static final Logger logger =
            LoggerFactory.getLogger(ChildAlertController.class);

    private final ChildAlertService childAlertService;

    /**
     * Initialise le contrôleur avec le service des alertes enfants.
     *
     * @param childAlertService service chargé des traitements
     *                          liés aux alertes enfants
     */
    public ChildAlertController(ChildAlertService childAlertService) {
        this.childAlertService = childAlertService;
    }

    /**
     * Recherche les enfants et les autres membres de leur foyer
     * à partir d'une adresse.
     *
     * @param address adresse recherchée
     * @return liste des enfants et des autres membres du foyer
     */
    @GetMapping("/childAlert")
    public List<ChildAlertDTO> getChildAlert(
            @RequestParam String address) {

        // INFO : réception de la requête.
        logger.info("Requête reçue : GET /childAlert?address={}", address);

        try {
            // DEBUG : début de la recherche des enfants.
            logger.debug("Recherche des enfants à l'adresse {}", address);

            List<Person> enfants =
                    childAlertService.getEnfantsParAdresse(address);

            logger.debug("{} enfant(s) trouvé(s) à cette adresse",
                    enfants.size());

            // Construction de la réponse contenant les enfants
            // et les autres membres de leur foyer.
            List<ChildAlertDTO> response = enfants.stream()
                    .map(enfant -> {

                        // Calcul de l'âge de l'enfant.
                        int age = childAlertService.calculerAge(
                                childAlertService.trouverDossierMedical(enfant)
                                        .getBirthdate());

                        logger.debug("Âge calculé pour {} {} : {} ans",
                                enfant.getFirstName(),
                                enfant.getLastName(),
                                age);

                        // Recherche des autres membres du foyer.
                        List<String> autresPersonnes =
                                childAlertService.getAutresMembresFoyer(enfant)
                                        .stream()
                                        .map(personne -> personne.getFirstName()
                                                + " " + personne.getLastName())
                                        .toList();

                        logger.debug("{} autre(s) membre(s) dans le foyer de {} {}",
                                autresPersonnes.size(),
                                enfant.getFirstName(),
                                enfant.getLastName());

                        return new ChildAlertDTO(
                                enfant.getFirstName(),
                                enfant.getLastName(),
                                age,
                                autresPersonnes);
                    })
                    .toList();

            // INFO : traitement terminé avec succès.
            logger.info("Réponse envoyée avec succès : {} enfant(s) trouvé(s)",
                    response.size());

            return response;

        } catch (RuntimeException e) {

            // ERROR : erreur survenue pendant le traitement.
            logger.error("Erreur lors du traitement de GET /childAlert pour l'adresse {}",
                    address, e);

            // L'exception est transmise à Spring pour conserver
            // le comportement actuel de gestion des erreurs.
            throw e;
        }
    }
}