package Com.SafetyNet.Controller;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import Com.SafetyNet.DTO.PersonInfoDTO;
import Com.SafetyNet.Repository.DataLoader;
import Com.SafetyNet.Repository.PersonRepository;
import Com.SafetyNet.Repository.MedicalRecordRepository;
import Com.SafetyNet.Service.PersonInfoService;

/**
 * Tests unitaires du contrôleur PersonInfoController.
 *
 * Vérifie la récupération des informations personnelles
 * et le comportement lorsque la personne est introuvable.
 */
class PersonInfoControllerTest {

    private PersonInfoController personInfoController;

    /**
     * Initialise les repositories, le service et le contrôleur
     * avant chaque test.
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

        PersonInfoService personInfoService = new PersonInfoService(
                personRepository,
                medicalRecordRepository);

        personInfoController =
                new PersonInfoController(personInfoService);
    }

    /**
     * Vérifie la réponse lorsque la personne existe.
     */
    @Test
    void testGetPersonInfoPersonneExistante() {
        ResponseEntity<PersonInfoDTO> response =
                personInfoController.getPersonInfo("John", "Boyd");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("John", response.getBody().getFirstName());
        assertEquals("Boyd", response.getBody().getLastName());
    }

    /**
     * Vérifie la réponse lorsque la personne n'existe pas.
     */
    @Test
    void testGetPersonInfoPersonneInexistante() {
        ResponseEntity<PersonInfoDTO> response =
                personInfoController.getPersonInfo("Inconnu", "Inconnu");

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }
}