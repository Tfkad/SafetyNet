package Com.SafetyNet.Service;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Com.SafetyNet.Model.Firestation;
import Com.SafetyNet.Repository.DataLoader;
import Com.SafetyNet.Repository.FirestationRepository;

/**
 * Tests unitaires du service FirestationManagementService.
 *
 * Vérifie l'ajout, la modification et la suppression
 * des correspondances entre adresses et casernes.
 */
class FirestationManagementServiceTest {

    private FirestationManagementService firestationManagementService;
    private FirestationRepository firestationRepository;

    /**
     * Initialise le repository et le service avant chaque test.
     *
     * @throws IOException si le fichier data.json ne peut pas être chargé
     */
    @BeforeEach
    void setUp() throws IOException {
        DataLoader dataLoader = new DataLoader();
        firestationRepository = new FirestationRepository(dataLoader);
        firestationManagementService =
                new FirestationManagementService(firestationRepository);
    }

    /**
     * Vérifie l'ajout d'une correspondance.
     */
    @Test
    void testAddFirestation() {
        Firestation firestation =
                new Firestation("1 Test Street", "5");

        firestationManagementService.addFirestation(firestation);

        assertFalse(firestationRepository
                .findAddressesByStation("5").isEmpty());
        assertTrue(firestationRepository.findByAddress("1 Test Street")
                .stream()
                .anyMatch(item -> item.getStation().equals("5")));
    }

    /**
     * Vérifie la modification du numéro de caserne.
     */
    @Test
    void testUpdateFirestation() {
        boolean updated = firestationManagementService.updateFirestation(
                "1509 Culver St", "5");

        assertTrue(updated);
        assertTrue(firestationRepository.findByAddress("1509 Culver St")
                .stream()
                .allMatch(item -> item.getStation().equals("5")));
    }

    /**
     * Vérifie la suppression d'une correspondance par adresse.
     */
    @Test
    void testDeleteFirestationByAddress() {
        boolean deleted = firestationManagementService
                .deleteFirestationByAddress("1509 Culver St");

        assertTrue(deleted);
        assertTrue(firestationRepository
                .findByAddress("1509 Culver St").isEmpty());
    }

    /**
     * Vérifie la suppression des correspondances par numéro de caserne.
     */
    @Test
    void testDeleteFirestationByStation() {
        boolean deleted = firestationManagementService
                .deleteFirestationByStation("1");

        assertTrue(deleted);
        assertTrue(firestationRepository
                .findAddressesByStation("1").isEmpty());
    }

    /**
     * Vérifie la modification d'une adresse inexistante.
     */
    @Test
    void testUpdateFirestationInexistante() {
        boolean updated = firestationManagementService.updateFirestation(
                "Adresse inconnue", "5");

        assertFalse(updated);
    }

    /**
     * Vérifie la suppression d'une adresse inexistante.
     */
    @Test
    void testDeleteFirestationByAddressInexistante() {
        boolean deleted = firestationManagementService
                .deleteFirestationByAddress("Adresse inconnue");

        assertFalse(deleted);
    }

    /**
     * Vérifie la suppression d'un numéro de caserne inexistant.
     */
    @Test
    void testDeleteFirestationByStationInexistante() {
        boolean deleted = firestationManagementService
                .deleteFirestationByStation("999");

        assertFalse(deleted);
    }
}