package Com.SafetyNet.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import Com.SafetyNet.Model.Person;
import Com.SafetyNet.Repository.PersonRepository;

/**
 * Service chargé de gérer les opérations CRUD sur les personnes.
 *
 * Il délègue les opérations d'ajout, de modification et de suppression
 * au PersonRepository.
 */
@Service
public class PersonManagementService {

    private static final Logger logger =
            LoggerFactory.getLogger(PersonManagementService.class);

    private final PersonRepository personRepository;

    /**
     * Initialise le service avec le repository des personnes.
     *
     * @param personRepository repository chargé de l'accès aux personnes
     */
    public PersonManagementService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    /**
     * Ajoute une nouvelle personne.
     *
     * @param person personne à ajouter
     */
    public void addPerson(Person person) {
        logger.info("Demande d'ajout d'une personne : {} {}",
                person.getFirstName(), person.getLastName());

        try {
            personRepository.save(person);
            logger.info("Personne ajoutée avec succès : {} {}",
                    person.getFirstName(), person.getLastName());
        } catch (Exception e) {
            logger.error("Erreur lors de l'ajout de la personne : {} {}",
                    person.getFirstName(), person.getLastName(), e);
            throw e;
        }
    }

    /**
     * Modifie les informations d'une personne existante.
     *
     * @param person personne contenant les nouvelles informations
     * @return true si la personne a été modifiée, false sinon
     */
    public boolean updatePerson(Person person) {
        logger.info("Demande de modification de la personne : {} {}",
                person.getFirstName(), person.getLastName());

        try {
            boolean updated = personRepository.update(person);

            if (updated) {
                logger.info("Personne modifiée avec succès : {} {}",
                        person.getFirstName(), person.getLastName());
            } else {
                logger.debug("Personne introuvable pour modification : {} {}",
                        person.getFirstName(), person.getLastName());
            }

            return updated;

        } catch (Exception e) {
            logger.error("Erreur lors de la modification de la personne : {} {}",
                    person.getFirstName(), person.getLastName(), e);
            throw e;
        }
    }

    /**
     * Supprime une personne à partir de son prénom et de son nom.
     *
     * @param firstName prénom de la personne
     * @param lastName nom de la personne
     * @return true si la personne a été supprimée, false sinon
     */
    public boolean deletePerson(String firstName, String lastName) {
        logger.info("Demande de suppression de la personne : {} {}",
                firstName, lastName);

        try {
            boolean deleted =
                    personRepository.deleteByFirstNameAndLastName(
                            firstName, lastName);

            if (deleted) {
                logger.info("Personne supprimée avec succès : {} {}",
                        firstName, lastName);
            } else {
                logger.debug("Personne introuvable pour suppression : {} {}",
                        firstName, lastName);
            }

            return deleted;

        } catch (Exception e) {
            logger.error("Erreur lors de la suppression de la personne : {} {}",
                    firstName, lastName, e);
            throw e;
        }
    }
}