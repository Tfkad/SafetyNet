package Com.SafetyNet.Controller;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import Com.SafetyNet.Model.Firestation;
import Com.SafetyNet.Repository.DataLoader;
import Com.SafetyNet.Repository.FirestationRepository;
import Com.SafetyNet.Service.FirestationManagementService;

/**
 * Tests unitaires du contrôleur FirestationManagementController.
 *
 * Vérifie les opérations d'ajout, de modification et de suppression
 * des correspondances entre adresses et casernes.
 */
class FirestationManagementControllerTest {

    private FirestationManagementController controller;
    private FirestationRepository repository;

    /**
     * Initialise le repository, le service et le contrôleur
     * avant chaque test.
     *
     * @throws IOException si le fichier data.json ne peut pas être chargé
     */
    @BeforeEach
    void setUp() throws IOException {
        DataLoader dataLoader = new DataLoader();
        repository = new FirestationRepository(dataLoader);

        FirestationManagementService service =
                new FirestationManagementService(repository);

        controller = new FirestationManagementController(service);
    }

    /**
     * Vérifie l'ajout d'une correspondance.
     */
    @Test
    void testAddFirestation() {
        Firestation firestation =
                new Firestation("1 Test Street", "5");

        ResponseEntity<Void> response =
                controller.addFirestation(firestation);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertFalse(repository.findByAddress("1 Test Street").isEmpty());
    }

    /**
     * Vérifie la modification du numéro de caserne.
     */
    @Test
    void testUpdateFirestation() {
        ResponseEntity<Void> response =
                controller.updateFirestation("1509 Culver St", "5");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(repository.findByAddress("1509 Culver St")
                .stream()
                .allMatch(item -> item.getStation().equals("5")));
    }

    /**
     * Vérifie la réponse pour une adresse inexistante lors d'une modification.
     */
    @Test
    void testUpdateFirestationInexistante() {
        ResponseEntity<Void> response =
                controller.updateFirestation("Adresse inconnue", "5");

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    /**
     * Vérifie la suppression par adresse.
     */
    @Test
    void testDeleteFirestationByAddress() {
        ResponseEntity<Void> response =
                controller.deleteFirestation("1509 Culver St", null);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(repository.findByAddress("1509 Culver St").isEmpty());
    }

    /**
     * Vérifie la suppression par numéro de caserne.
     */
    @Test
    void testDeleteFirestationByStation() {
        ResponseEntity<Void> response =
                controller.deleteFirestation(null, "1");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(repository.findAddressesByStation("1").isEmpty());
    }

    /**
     * Vérifie la réponse pour une adresse inexistante lors d'une suppression.
     */
    @Test
    void testDeleteFirestationByAddressInexistante() {
        ResponseEntity<Void> response =
                controller.deleteFirestation("Adresse inconnue", null);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    /**
     * Vérifie la réponse pour un numéro de caserne inexistant.
     */
    @Test
    void testDeleteFirestationByStationInexistante() {
        ResponseEntity<Void> response =
                controller.deleteFirestation(null, "999");

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    /**
     * Vérifie qu'une suppression sans paramètre est refusée.
     */
    @Test
    void testDeleteFirestationSansParametre() {
        ResponseEntity<Void> response =
                controller.deleteFirestation(null, null);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    /**
     * Vérifie qu'une suppression avec les deux paramètres est refusée.
     */
    @Test
    void testDeleteFirestationAvecDeuxParametres() {
        ResponseEntity<Void> response =
                controller.deleteFirestation("1509 Culver St", "1");

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }
}