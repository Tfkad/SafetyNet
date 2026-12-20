package Com.SafetyNet.Controller;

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
        return fireAlertService.getFireAlert(address);
    }
}
