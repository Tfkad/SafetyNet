package Com.SafetyNet.Controller;

import java.util.List;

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

        List<Person> enfants =
                childAlertService.getEnfantsParAdresse(address);

        return enfants.stream()
                .map(enfant -> {
                    int age = childAlertService.calculerAge(
                            childAlertService.trouverDossierMedical(enfant)
                                    .getBirthdate());

                    List<String> autresPersonnes =
                            childAlertService.getAutresMembresFoyer(enfant)
                                    .stream()
                                    .map(personne -> personne.getFirstName()
                                            + " " + personne.getLastName())
                                    .toList();

                    return new ChildAlertDTO(
                            enfant.getFirstName(),
                            enfant.getLastName(),
                            age,
                            autresPersonnes);
                })
                .toList();
    }
}