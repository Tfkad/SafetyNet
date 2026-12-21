package Com.SafetyNet.Controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import Com.SafetyNet.Model.MedicalRecord;
import Com.SafetyNet.Repository.DataLoader;
import Com.SafetyNet.Repository.MedicalRecordRepository;
import Com.SafetyNet.Service.MedicalRecordManagementService;

/**
 * Tests unitaires du contrôleur de gestion des dossiers médicaux.
 */
class MedicalRecordManagementControllerTest {

    private MedicalRecordRepository medicalRecordRepository;
    private MedicalRecordManagementController controller;

    /**
     * Initialise les dépendances avant chaque test.
     *
     * @throws IOException si le fichier data.json ne peut pas être chargé
     */
    @BeforeEach
    void setUp() throws IOException {
        DataLoader dataLoader = new DataLoader();

        medicalRecordRepository =
                new MedicalRecordRepository(dataLoader);

        MedicalRecordManagementService service =
                new MedicalRecordManagementService(medicalRecordRepository);

        controller = new MedicalRecordManagementController(service);
    }

    /**
     * Vérifie qu'un dossier médical peut être ajouté.
     */
    @Test
    void testAddMedicalRecord() {
        MedicalRecord record = new MedicalRecord(
                "Test", "Person", "01/01/2000",
                List.of("medication:10mg"), List.of("allergy"));

        ResponseEntity<Void> response =
                controller.addMedicalRecord(record);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(medicalRecordRepository
                .findByFirstNameAndLastName("Test", "Person"));
    }

    /**
     * Vérifie qu'un dossier médical existant peut être modifié.
     */
    @Test
    void testUpdateMedicalRecord() {
        MedicalRecord record = new MedicalRecord(
                "John", "Boyd", "01/01/1990",
                List.of("newMedication"), List.of("newAllergy"));

        ResponseEntity<Void> response =
                controller.updateMedicalRecord(record);

        assertEquals(HttpStatus.OK, response.getStatusCode());

        MedicalRecord updated = medicalRecordRepository
                .findByFirstNameAndLastName("John", "Boyd");

        assertNotNull(updated);
        assertEquals("01/01/1990", updated.getBirthdate());
        assertEquals(List.of("newMedication"), updated.getMedications());
        assertEquals(List.of("newAllergy"), updated.getAllergies());
    }

    /**
     * Vérifie qu'une modification impossible retourne une erreur 404.
     */
    @Test
    void testUpdateMedicalRecordNotFound() {
        MedicalRecord record = new MedicalRecord(
                "Unknown", "Person", "01/01/2000",
                List.of(), List.of());

        ResponseEntity<Void> response =
                controller.updateMedicalRecord(record);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    /**
     * Vérifie qu'un dossier médical peut être supprimé.
     */
    @Test
    void testDeleteMedicalRecord() {
        ResponseEntity<Void> response =
                controller.deleteMedicalRecord("John", "Boyd");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNull(medicalRecordRepository
                .findByFirstNameAndLastName("John", "Boyd"));
    }

    /**
     * Vérifie qu'une suppression impossible retourne une erreur 404.
     */
    @Test
    void testDeleteMedicalRecordNotFound() {
        ResponseEntity<Void> response =
                controller.deleteMedicalRecord("Unknown", "Person");

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }
}