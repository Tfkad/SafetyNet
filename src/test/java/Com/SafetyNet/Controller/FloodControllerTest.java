package Com.SafetyNet.Controller;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Com.SafetyNet.DTO.FloodAddressDTO;
import Com.SafetyNet.Repository.DataLoader;
import Com.SafetyNet.Repository.PersonRepository;
import Com.SafetyNet.Repository.FirestationRepository;
import Com.SafetyNet.Repository.MedicalRecordRepository;
import Com.SafetyNet.Service.FloodService;

/**
 * Tests unitaires du contrôleur FloodController.
 *
 * Vérifie la récupération des habitants regroupés par adresse
 * pour plusieurs casernes.
 */
class FloodControllerTest {

    private FloodController floodController;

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

        FirestationRepository firestationRepository =
                new FirestationRepository(dataLoader);

        MedicalRecordRepository medicalRecordRepository =
                new MedicalRecordRepository(dataLoader);

        FloodService floodService = new FloodService(
                personRepository,
                medicalRecordRepository,
                firestationRepository);

        floodController = new FloodController(floodService);
    }

    /**
     * Vérifie la récupération des foyers desservis
     * par les casernes 1 et 2.
     */
    @Test
    void testGetFloodStations() {
        List<FloodAddressDTO> response =
                floodController.getFloodStations(List.of("1", "2"));

        assertNotNull(response);
        assertFalse(response.isEmpty());

        assertTrue(response.stream().allMatch(
                foyer -> foyer.getAddress() != null
                        && foyer.getPersons() != null));
    }
}