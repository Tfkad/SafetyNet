package Com.SafetyNet.Controller;

import java.util.List;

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
        return communityEmailService.getEmailsParVille(city);
    }
}