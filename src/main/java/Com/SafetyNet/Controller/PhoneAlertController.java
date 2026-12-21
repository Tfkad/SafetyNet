package Com.SafetyNet.Controller;

import java.util.List;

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

        return phoneAlertService.getTelephonesParCaserne(firestation);
    }

}