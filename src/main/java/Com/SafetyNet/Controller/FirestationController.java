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
 * Le contrôleur retourne ensuite un objet FirestationResponse
 * contenant la liste des habitants concernés ainsi que le nombre
 * d'adultes et d'enfants.
 *
 * Il assure également la journalisation des requêtes reçues
 * et des réponses envoyées grâce à SLF4J.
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
     *
     * Il permet notamment de tracer la réception d'une requête
     * et les principales informations de la réponse envoyée.
     */
    private static final Logger logger =
            LoggerFactory.getLogger(FirestationController.class);

    /**
     * Service chargé de rechercher les habitants desservis
     * par une caserne et de préparer les données de réponse.
     *
     * La logique métier est déléguée à ce service afin de respecter
     * la séparation des responsabilités entre le contrôleur
     * et la couche métier de l'application.
     */
    private final FirestationService firestationService;

    /**
     * Initialise le contrôleur avec le service FirestationService.
     *
     * L'injection par constructeur permet à Spring de fournir
     * automatiquement l'instance du service nécessaire au traitement
     * des requêtes.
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
     * Le traitement se déroule en plusieurs étapes :
     * 1. Réception du numéro de la caserne.
     * 2. Journalisation de la requête reçue.
     * 3. Appel du service FirestationService pour récupérer
     *    les habitants concernés et calculer les effectifs.
     * 4. Journalisation du nombre d'adultes et d'enfants.
     * 5. Retour de l'objet FirestationResponse.
     *
     * Spring Boot convertit automatiquement l'objet retourné
     * en JSON pour constituer la réponse HTTP.
     *
     * Exemple de requête :
     * GET http://localhost:8080/firestation?stationNumber=1
     *
     * @param stationNumber numéro de la caserne recherchée,
     *                      transmis dans les paramètres de l'URL
     * @return objet FirestationResponse contenant la liste des habitants,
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

        // Appel du service pour construire les données de réponse.
        FirestationResponseDTO response =
                firestationService.getFirestationResponse(stationNumber);

        // Journalisation des effectifs présents dans la réponse.
        logger.info(
                "Réponse envoyée : {} adultes et {} enfants",
                response.getAdultCount(),
                response.getChildCount()
        );

        // Retour de la réponse, automatiquement convertie en JSON par Spring.
        return response;
    }
}
