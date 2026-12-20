package Com.SafetyNet.Service;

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

/**
 * Tests unitaires du service FloodService.
 *
 * Vérifie le calcul des âges et la récupération
 * des habitants regroupés par adresse pour plusieurs casernes.
 */
class FloodServiceTest {

    private FloodService floodService;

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

        FirestationRepository firestationRepository =
                new FirestationRepository(dataLoader);

        MedicalRecordRepository medicalRecordRepository =
                new MedicalRecordRepository(dataLoader);

        floodService = new FloodService(
                personRepository,
                medicalRecordRepository,
                firestationRepository);
    }

    /**
     * Vérifie le calcul de l'âge d'une personne.
     */
    @Test
    void testCalculerAge() {
        int age = floodService.calculerAge("01/01/2000");

        assertTrue(age >= 25);
    }

    /**
     * Vérifie la récupération des habitants pour plusieurs casernes.
     */
    @Test
    void testGetFloodStations() {
        List<FloodAddressDTO> response =
                floodService.getFloodStations(List.of("1", "2"));

        assertNotNull(response);
        assertFalse(response.isEmpty());

        assertTrue(response.stream().allMatch(
                foyer -> foyer.getAddress() != null
                        && foyer.getPersons() != null));
    }
}