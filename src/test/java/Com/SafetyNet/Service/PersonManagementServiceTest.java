package Com.SafetyNet.Service;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Com.SafetyNet.Model.Person;
import Com.SafetyNet.Repository.DataLoader;
import Com.SafetyNet.Repository.PersonRepository;

/**
 * Tests unitaires du service PersonManagementService.
 *
 * Vérifie l'ajout, la modification et la suppression des personnes.
 */
class PersonManagementServiceTest {

    private PersonManagementService personManagementService;
    private PersonRepository personRepository;

    /**
     * Initialise le repository et le service avant chaque test.
     *
     * @throws IOException si le fichier data.json ne peut pas être chargé
     */
    @BeforeEach
    void setUp() throws IOException {
        DataLoader dataLoader = new DataLoader();
        personRepository = new PersonRepository(dataLoader);
        personManagementService =
                new PersonManagementService(personRepository);
    }

    /**
     * Vérifie l'ajout d'une personne.
     */
    @Test
    void testAddPerson() {
        Person person = new Person(
                "Test", "Person", "1 Test Street",
                "Culver", "90210", "1234567890", "test@email.com");

        personManagementService.addPerson(person);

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

        boolean updated = personManagementService.updatePerson(person);

        assertTrue(updated);
        assertEquals("Nouvelle adresse",
                personRepository.findByFirstNameAndLastName(
                        "John", "Boyd").getAddress());
    }

    /**
     * Vérifie la suppression d'une personne existante.
     */
    @Test
    void testDeletePerson() {
        boolean deleted = personManagementService.deletePerson(
                "John", "Boyd");

        assertTrue(deleted);
        assertNull(personRepository.findByFirstNameAndLastName(
                "John", "Boyd"));
    }

    /**
     * Vérifie la modification d'une personne inexistante.
     */
    @Test
    void testUpdatePersonInexistante() {
        Person person = new Person(
                "Inconnu", "Personne", "1 Test Street",
                "Culver", "90210", "1234567890", "test@email.com");

        boolean updated = personManagementService.updatePerson(person);

        assertFalse(updated);
    }

    /**
     * Vérifie la suppression d'une personne inexistante.
     */
    @Test
    void testDeletePersonInexistante() {
        boolean deleted = personManagementService.deletePerson(
                "Inconnu", "Personne");

        assertFalse(deleted);
    }
}