package Com.SafetyNet.Controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Com.SafetyNet.DTO.FloodAddressDTO;
import Com.SafetyNet.Service.FloodService;

/**
 * Contrôleur chargé de gérer les alertes d'inondation.
 *
 * Il expose l'endpoint GET /flood/stations permettant
 * de récupérer les habitants desservis par plusieurs casernes.
 */
@RestController
public class FloodController {

    // Logger utilisé pour tracer les requêtes et les traitements.
    private static final Logger logger =
            LoggerFactory.getLogger(FloodController.class);

    private final FloodService floodService;

    /**
     * Initialise le contrôleur avec le service des alertes d'inondation.
     *
     * @param floodService service chargé du traitement des alertes
     */
    public FloodController(FloodService floodService) {
        this.floodService = floodService;
    }

    /**
     * Récupère les habitants regroupés par adresse pour plusieurs casernes.
     *
     * @param stations numéros des casernes recherchées
     * @return liste des foyers et de leurs habitants
     */
    @GetMapping("/flood/stations")
    public List<FloodAddressDTO> getFloodStations(
            @RequestParam List<String> stations) {

        // INFO : réception de la requête.
        logger.info("Requête reçue : GET /flood/stations?stations={}", stations);

        try {
            // DEBUG : début de la recherche des habitants.
            logger.debug("Recherche des foyers desservis par les casernes {}",
                    stations);

            List<FloodAddressDTO> response =
                    floodService.getFloodStations(stations);

            // DEBUG : nombre de foyers récupérés.
            logger.debug("{} foyer(s) trouvé(s)", response.size());

            // INFO : traitement terminé avec succès.
            logger.info("Réponse envoyée avec succès pour les casernes {}",
                    stations);

            return response;

        } catch (RuntimeException e) {

            // ERROR : erreur survenue pendant le traitement.
            logger.error("Erreur lors du traitement de GET /flood/stations pour les casernes {}",
                    stations, e);

            // Transmission de l'exception à Spring.
            throw e;
        }
    }
}