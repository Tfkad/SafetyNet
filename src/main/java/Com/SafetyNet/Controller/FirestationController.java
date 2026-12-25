package Com.SafetyNet.Controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Com.SafetyNet.DTO.FirestationResponseDTO;
import Com.SafetyNet.Service.FirestationService;

/**
 * Contrôleur chargé de gérer les requêtes HTTP relatives
 * à l'endpoint GET /firestation.
 *
 * Ce contrôleur constitue le point d'entrée de l'application
 * pour les demandes concernant les habitants desservis
 * par une caserne de pompiers.
 *
 * Il reçoit le numéro de la caserne transmis dans les paramètres
 * de l'URL, puis délègue le traitement des données au service
 * FirestationService.
 *
 * Le contrôleur retourne ensuite un objet FirestationResponseDTO
 * contenant la liste des habitants concernés ainsi que le nombre
 * d'adultes et d'enfants.
 *
 * Il assure également la journalisation des requêtes reçues,
 * des réponses envoyées et des éventuelles erreurs grâce à SLF4J.
 *
 * L'annotation @RestController indique à Spring que cette classe
 * traite des requêtes HTTP et que les objets retournés sont
 * automatiquement convertis en réponses JSON.
 */
@RestController
public class FirestationController {

    /**
     * Logger utilisé pour enregistrer les événements liés
     * au traitement des requêtes HTTP.
     */
    private static final Logger logger =
            LoggerFactory.getLogger(FirestationController.class);

    /**
     * Service chargé de rechercher les habitants desservis
     * par une caserne et de préparer les données de réponse.
     */
    private final FirestationService firestationService;

    /**
     * Initialise le contrôleur avec le service FirestationService.
     *
     * @param firestationService service chargé de traiter les informations
     *                           relatives aux casernes de pompiers
     */
    public FirestationController(FirestationService firestationService) {
        this.firestationService = firestationService;
    }

    /**
     * Récupère les habitants desservis par une caserne de pompiers.
     *
     * Cette méthode répond à une requête HTTP GET sur l'endpoint
     * /firestation.
     *
     * Le numéro de la caserne est transmis dans le paramètre
     * stationNumber de l'URL.
     *
     * @param stationNumber numéro de la caserne recherchée
     * @return objet FirestationResponseDTO contenant les habitants,
     *         le nombre d'adultes et le nombre d'enfants
     */
    @GetMapping("/firestation")
    public FirestationResponseDTO getFirestation(
            @RequestParam String stationNumber) {

        // Journalisation de la réception de la requête.
        logger.info(
                "Requête reçue : GET /firestation?stationNumber={}",
                stationNumber
        );

        try {
            // Journalisation du début du traitement.
            logger.debug(
                    "Recherche des habitants desservis par la caserne {}",
                    stationNumber
            );

            // Appel du service pour construire les données de réponse.
            FirestationResponseDTO response =
                    firestationService.getFirestationResponse(stationNumber);

            // Journalisation des informations calculées.
            logger.debug(
                    "Résultat du traitement : {} adultes et {} enfants",
                    response.getAdultCount(),
                    response.getChildCount()
            );

            // Journalisation de la réponse envoyée.
            logger.info(
                    "Réponse envoyée avec succès pour la caserne {}",
                    stationNumber
            );

            // Retour de la réponse, automatiquement convertie en JSON par Spring.
            return response;

        } catch (RuntimeException e) {

            // Journalisation de l'erreur rencontrée.
            logger.error(
                    "Erreur lors du traitement de GET /firestation pour la caserne {}",
                    stationNumber,
                    e
            );

            // L'exception est propagée pour être traitée par Spring.
            throw e;
        }
    }
}