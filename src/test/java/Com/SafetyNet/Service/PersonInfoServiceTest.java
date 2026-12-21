package Com.SafetyNet.Service;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Com.SafetyNet.DTO.PersonInfoDTO;
import Com.SafetyNet.Repository.DataLoader;
import Com.SafetyNet.Repository.PersonRepository;
import Com.SafetyNet.Repository.MedicalRecordRepository;

/**
 * Tests unitaires du service PersonInfoService.
 *
 * Vérifie le calcul de l'âge et la récupération
 * des informations personnelles et médicales.
 */
class PersonInfoServiceTest {

    private PersonInfoService personInfoService;

    /**
     * Initialise les repositories et le service avant chaque test.
     *
     * @throws IOException si le fichier data.json ne peut pas être chargé
     */
    @BeforeEach
    void setUp() throws IOException {
        DataLoader dataLoader = new DataLoader();

        PersonRepository personRepository =
                new PersonRepository(dataLoader);

        MedicalRecordRepository medicalRecordRepository =
                new MedicalRecordRepository(dataLoader);

        personInfoService = new PersonInfoService(
                personRepository,
                medicalRecordRepository);
    }

    /**
     * Vérifie le calcul de l'âge d'une personne.
     */
    @Test
    void testCalculerAge() {
        int age = personInfoService.calculerAge("01/01/2000");

        assertTrue(age >= 25);
    }

    /**
     * Vérifie la récupération des informations d'une personne existante.
     */
    @Test
    void testGetPersonInfo() {
        PersonInfoDTO response =
                personInfoService.getPersonInfo("John", "Boyd");

        assertNotNull(response);
        assertEquals("John", response.getFirstName());
        assertEquals("Boyd", response.getLastName());
        assertNotNull(response.getAddress());
        assertNotNull(response.getEmail());
        assertNotNull(response.getMedications());
        assertNotNull(response.getAllergies());
        assertTrue(response.getAge() >= 0);
    }

    /**
     * Vérifie le comportement lorsque la personne n'existe pas.
     */
    @Test
    void testGetPersonInfoPersonneInexistante() {
        PersonInfoDTO response =
                personInfoService.getPersonInfo("Inconnu", "Inconnu");

        assertNull(response);
    }
}