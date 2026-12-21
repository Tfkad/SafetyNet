package Com.SafetyNet.Controller;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.List;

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
 * et le comportement lorsque le nom de famille est introuvable.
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

        PersonInfoService personInfoService =
                new PersonInfoService(personRepository, medicalRecordRepository);

        personInfoController =
                new PersonInfoController(personInfoService);
    }

    /**
     * Vérifie la réponse lorsque le nom de famille existe.
     */
    @Test
    void testGetPersonInfoNomExistant() {
        ResponseEntity<List<PersonInfoDTO>> response =
                personInfoController.getPersonInfo("Boyd");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertFalse(response.getBody().isEmpty());

        PersonInfoDTO person = response.getBody().get(0);

        assertEquals("John", person.getFirstName());
        assertEquals("Boyd", person.getLastName());
    }

    /**
     * Vérifie la réponse lorsque le nom de famille n'existe pas.
     */
    @Test
    void testGetPersonInfoNomInexistant() {
        ResponseEntity<List<PersonInfoDTO>> response =
                personInfoController.getPersonInfo("NomInconnu");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isEmpty());
    }
}