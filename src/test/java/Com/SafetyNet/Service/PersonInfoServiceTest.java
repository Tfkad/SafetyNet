package Com.SafetyNet.Service;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Com.SafetyNet.Model.Person;
import Com.SafetyNet.Repository.DataLoader;
import Com.SafetyNet.Repository.PersonRepository;
import Com.SafetyNet.Repository.MedicalRecordRepository;
import Com.SafetyNet.DTO.PersonInfoDTO;

/**
 * Tests unitaires du service PersonInfoService.
 *
 * Vérifie la recherche des habitants par nom de famille
 * et la récupération de leurs informations personnelles et médicales.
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
        PersonRepository personRepository = new PersonRepository(dataLoader);
        MedicalRecordRepository medicalRecordRepository =
                new MedicalRecordRepository(dataLoader);

        personInfoService = new PersonInfoService(
                personRepository, medicalRecordRepository);
    }

    @Test
    void testCalculerAge() {
        int age = personInfoService.calculerAge("01/01/2000");
        assertTrue(age >= 25);
    }

    @Test
    void testGetPersonInfo() {
        List<PersonInfoDTO> persons =
                personInfoService.getPersonInfo("Boyd");

        assertNotNull(persons);
        assertFalse(persons.isEmpty());

        PersonInfoDTO person = persons.get(0);
        assertEquals("John", person.getFirstName());
        assertEquals("Boyd", person.getLastName());
        assertNotNull(person.getAddress());
        assertNotNull(person.getEmail());
        assertNotNull(person.getMedications());
        assertNotNull(person.getAllergies());
    }

    @Test
    void testGetPersonInfoLastNameUnknown() {
        List<PersonInfoDTO> persons =
                personInfoService.getPersonInfo("NomInconnu");

        assertNotNull(persons);
        assertTrue(persons.isEmpty());
    }
}