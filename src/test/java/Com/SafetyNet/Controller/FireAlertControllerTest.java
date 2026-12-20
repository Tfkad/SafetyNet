package Com.SafetyNet.Controller;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Com.SafetyNet.DTO.FireAlertDTO;
import Com.SafetyNet.Repository.DataLoader;
import Com.SafetyNet.Repository.FirestationRepository;
import Com.SafetyNet.Repository.MedicalRecordRepository;
import Com.SafetyNet.Repository.PersonRepository;
import Com.SafetyNet.Service.FireAlertService;

/**
 * Tests du contrôleur FireAlertController.
 *
 * Vérifie que l'endpoint /fire retourne correctement
 * les informations des habitants et leur numéro de caserne.
 */
class FireAlertControllerTest {

    private FireAlertController fireAlertController;

    /**
     * Initialise les repositories, le service et le contrôleur.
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

        FireAlertService fireAlertService = new FireAlertService(
                personRepository,
                medicalRecordRepository,
                firestationRepository);

        fireAlertController = new FireAlertController(fireAlertService);
    }

    /**
     * Vérifie la réponse de l'endpoint /fire.
     */
    @Test
    void testGetFireAlert() {
        FireAlertDTO response =
                fireAlertController.getFireAlert("1509 Culver St");

        assertNotNull(response);
        assertNotNull(response.getPersons());
        assertFalse(response.getPersons().isEmpty());
        assertNotNull(response.getStationNumber());
    }
}