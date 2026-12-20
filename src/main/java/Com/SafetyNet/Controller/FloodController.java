package Com.SafetyNet.Controller;

import java.util.List;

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
        return floodService.getFloodStations(stations);
    }
}