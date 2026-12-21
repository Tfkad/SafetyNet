package Com.SafetyNet.Controller;

import java.util.List;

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
     * Recherche les informations personnelles et médicales
     * de tous les habitants portant le nom indiqué.
     *
     * @param lastName nom de famille recherché
     * @return liste des informations des personnes correspondantes
     */
    @GetMapping("/personInfo")
    public ResponseEntity<List<PersonInfoDTO>> getPersonInfo(
            @RequestParam String lastName) {

        List<PersonInfoDTO> persons =
                personInfoService.getPersonInfo(lastName);

        return ResponseEntity.ok(persons);
    }
}