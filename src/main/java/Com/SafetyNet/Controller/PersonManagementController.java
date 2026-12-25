package Com.SafetyNet.Controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

    // Logger utilisé pour tracer les requêtes et les traitements.
    private static final Logger logger =
            LoggerFactory.getLogger(PersonManagementController.class);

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

        logger.info("Requête reçue : POST /person");

        try {
            logger.debug("Ajout de la personne {} {}",
                    person.getFirstName(), person.getLastName());

            personManagementService.addPerson(person);

            logger.info("Personne {} {} ajoutée avec succès",
                    person.getFirstName(), person.getLastName());

            return ResponseEntity.status(HttpStatus.CREATED).build();

        } catch (RuntimeException e) {
            logger.error("Erreur lors de l'ajout de la personne {} {}",
                    person.getFirstName(), person.getLastName(), e);
            throw e;
        }
    }

    /**
     * Modifie les informations d'une personne existante.
     *
     * @param person personne contenant les nouvelles informations
     * @return réponse HTTP 200 OK ou 404 NOT FOUND
     */
    @PutMapping("/person")
    public ResponseEntity<Void> updatePerson(@RequestBody Person person) {

        logger.info("Requête reçue : PUT /person");

        try {
            logger.debug("Modification de la personne {} {}",
                    person.getFirstName(), person.getLastName());

            boolean updated = personManagementService.updatePerson(person);

            if (!updated) {
                logger.info("Modification impossible : personne {} {} introuvable",
                        person.getFirstName(), person.getLastName());

                return ResponseEntity.notFound().build();
            }

            logger.info("Personne {} {} modifiée avec succès",
                    person.getFirstName(), person.getLastName());

            return ResponseEntity.ok().build();

        } catch (RuntimeException e) {
            logger.error("Erreur lors de la modification de la personne {} {}",
                    person.getFirstName(), person.getLastName(), e);
            throw e;
        }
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

        logger.info("Requête reçue : DELETE /person?firstName={}&lastName={}",
                firstName, lastName);

        try {
            logger.debug("Suppression de la personne {} {}",
                    firstName, lastName);

            boolean deleted = personManagementService.deletePerson(
                    firstName, lastName);

            if (!deleted) {
                logger.info("Suppression impossible : personne {} {} introuvable",
                        firstName, lastName);

                return ResponseEntity.notFound().build();
            }

            logger.info("Personne {} {} supprimée avec succès",
                    firstName, lastName);

            return ResponseEntity.ok().build();

        } catch (RuntimeException e) {
            logger.error("Erreur lors de la suppression de la personne {} {}",
                    firstName, lastName, e);
            throw e;
        }
    }
}