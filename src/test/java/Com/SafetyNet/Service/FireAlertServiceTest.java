package Com.SafetyNet.Service;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Com.SafetyNet.DTO.FireAlertDTO;
import Com.SafetyNet.Model.Person;
import Com.SafetyNet.Repository.DataLoader;
import Com.SafetyNet.Repository.FirestationRepository;
import Com.SafetyNet.Repository.MedicalRecordRepository;
import Com.SafetyNet.Repository.PersonRepository;

/**
 * Tests unitaires du service FireAlertService.
 *
 * Vérifie le calcul de l'âge et la récupération des informations
 * des habitants concernés par une alerte incendie.
 */
class FireAlertServiceTest {

    private FireAlertService fireAlertService;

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

        FirestationRepository firestationRepository =
                new FirestationRepository(dataLoader);

        fireAlertService = new FireAlertService(
                personRepository,
                medicalRecordRepository,
                firestationRepository);
    }

    /**
     * Vérifie le calcul de l'âge à partir d'une date de naissance.
     */
    @Test
    void testCalculerAge() {
        int age = fireAlertService.calculerAge("01/01/2000");

        assertTrue(age >= 25);
    }

    /**
     * Vérifie la récupération des habitants et du numéro de caserne.
     */
    @Test
    void testGetFireAlert() {
        FireAlertDTO response =
                fireAlertService.getFireAlert("1509 Culver St");

        assertNotNull(response);
        assertNotNull(response.getPersons());
        assertFalse(response.getPersons().isEmpty());
        assertNotNull(response.getStationNumber());
    }
}