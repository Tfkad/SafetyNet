package Com.SafetyNet.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Com.SafetyNet.Model.Person;
import Com.SafetyNet.Service.PersonManagementService;

/**
 * Contrôleur chargé de gérer les opérations CRUD sur les personnes.
 *
 * Il expose les routes permettant d'ajouter, de modifier
 * et de supprimer une personne.
 */
@RestController
public class PersonManagementController {

    private final PersonManagementService personManagementService;

    /**
     * Initialise le contrôleur avec le service de gestion des personnes.
     *
     * @param personManagementService service de gestion des personnes
     */
    public PersonManagementController(
            PersonManagementService personManagementService) {
        this.personManagementService = personManagementService;
    }

    /**
     * Ajoute une nouvelle personne.
     *
     * @param person personne à ajouter
     * @return réponse HTTP 201 CREATED
     */
    @PostMapping("/person")
    public ResponseEntity<Void> addPerson(@RequestBody Person person) {
        personManagementService.addPerson(person);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    /**
     * Modifie les informations d'une personne existante.
     *
     * @param person personne contenant les nouvelles informations
     * @return réponse HTTP 200 OK ou 404 NOT FOUND
     */
    @PutMapping("/person")
    public ResponseEntity<Void> updatePerson(@RequestBody Person person) {
        boolean updated = personManagementService.updatePerson(person);

        if (!updated) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().build();
    }

    /**
     * Supprime une personne à partir de son prénom et de son nom.
     *
     * @param firstName prénom de la personne
     * @param lastName nom de la personne
     * @return réponse HTTP 200 OK ou 404 NOT FOUND
     */
    @DeleteMapping("/person")
    public ResponseEntity<Void> deletePerson(
            @RequestParam String firstName,
            @RequestParam String lastName) {

        boolean deleted = personManagementService.deletePerson(
                firstName, lastName);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().build();
    }
}