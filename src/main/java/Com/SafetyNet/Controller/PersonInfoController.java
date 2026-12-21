package Com.SafetyNet.Controller;

import org.springframework.http.HttpStatus;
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
     * Recherche les informations personnelles et médicales d'une personne.
     *
     * @param firstName prénom recherché
     * @param lastName nom recherché
     * @return informations de la personne ou réponse 404 si elle n'existe pas
     */
    @GetMapping("/personInfo")
    public ResponseEntity<PersonInfoDTO> getPersonInfo(
            @RequestParam String firstName,
            @RequestParam String lastName) {

        PersonInfoDTO personInfo =
                personInfoService.getPersonInfo(firstName, lastName);

        if (personInfo == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(personInfo);
    }
}