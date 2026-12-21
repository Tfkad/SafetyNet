package Com.SafetyNet.Controller;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import Com.SafetyNet.Model.Person;
import Com.SafetyNet.Repository.DataLoader;
import Com.SafetyNet.Repository.PersonRepository;
import Com.SafetyNet.Service.PersonManagementService;

/**
 * Tests unitaires du contrôleur PersonManagementController.
 *
 * Vérifie les opérations d'ajout, de modification et de suppression
 * d'une personne.
 */
class PersonManagementControllerTest {

    private PersonManagementController personManagementController;

    private PersonRepository personRepository;

    /**
     * Initialise le repository, le service et le contrôleur
     * avant chaque test.
     *
     * @throws IOException si le fichier data.json ne peut pas être chargé
     */
    @BeforeEach
    void setUp() throws IOException {
        DataLoader dataLoader = new DataLoader();
        personRepository = new PersonRepository(dataLoader);

        PersonManagementService personManagementService =
                new PersonManagementService(personRepository);

        personManagementController =
                new PersonManagementController(personManagementService);
    }

    /**
     * Vérifie l'ajout d'une personne.
     */
    @Test
    void testAddPerson() {
        Person person = new Person(
                "Test", "Person", "1 Test Street",
                "Culver", "90210", "1234567890", "test@email.com");

        ResponseEntity<Void> response =
                personManagementController.addPerson(person);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(personRepository.findByFirstNameAndLastName(
                "Test", "Person"));
    }

    /**
     * Vérifie la modification d'une personne existante.
     */
    @Test
    void testUpdatePerson() {
        Person person = personRepository.findByFirstNameAndLastName(
                "John", "Boyd");

        assertNotNull(person);
        person.setAddress("Nouvelle adresse");

        ResponseEntity<Void> response =
                personManagementController.updatePerson(person);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Nouvelle adresse",
                personRepository.findByFirstNameAndLastName(
                        "John", "Boyd").getAddress());
    }

    /**
     * Vérifie la réponse lorsque la personne à modifier n'existe pas.
     */
    @Test
    void testUpdatePersonInexistante() {
        Person person = new Person(
                "Inconnu", "Personne", "1 Test Street",
                "Culver", "90210", "1234567890", "test@email.com");

        ResponseEntity<Void> response =
                personManagementController.updatePerson(person);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    /**
     * Vérifie la suppression d'une personne existante.
     */
    @Test
    void testDeletePerson() {
        ResponseEntity<Void> response =
                personManagementController.deletePerson("John", "Boyd");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNull(personRepository.findByFirstNameAndLastName(
                "John", "Boyd"));
    }

    /**
     * Vérifie la réponse lorsque la personne à supprimer n'existe pas.
     */
    @Test
    void testDeletePersonInexistante() {
        ResponseEntity<Void> response =
                personManagementController.deletePerson(
                        "Inconnu", "Personne");

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }
}