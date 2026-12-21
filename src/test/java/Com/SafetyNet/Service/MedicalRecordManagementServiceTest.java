package Com.SafetyNet.Service;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Com.SafetyNet.Model.MedicalRecord;
import Com.SafetyNet.Repository.DataLoader;
import Com.SafetyNet.Repository.MedicalRecordRepository;

/**
 * Tests unitaires du service MedicalRecordManagementService.
 *
 * Vérifie l'ajout, la modification et la suppression des dossiers médicaux.
 */
class MedicalRecordManagementServiceTest {

    private MedicalRecordManagementService medicalRecordManagementService;
    private MedicalRecordRepository medicalRecordRepository;

    /**
     * Initialise le repository et le service avant chaque test.
     *
     * @throws IOException si le fichier data.json ne peut pas être chargé
     */
    @BeforeEach
    void setUp() throws IOException {
        DataLoader dataLoader = new DataLoader();
        medicalRecordRepository = new MedicalRecordRepository(dataLoader);
        medicalRecordManagementService =
                new MedicalRecordManagementService(medicalRecordRepository);
    }

    /**
     * Vérifie l'ajout d'un dossier médical.
     */
    @Test
    void testAddMedicalRecord() {
        MedicalRecord medicalRecord = new MedicalRecord(
                "Test", "Person", "01/01/2000",
                List.of("medicament:100mg"), List.of("allergie"));

        medicalRecordManagementService.addMedicalRecord(medicalRecord);

        assertNotNull(medicalRecordRepository.findByFirstNameAndLastName(
                "Test", "Person"));
    }

    /**
     * Vérifie la modification d'un dossier médical existant.
     */
    @Test
    void testUpdateMedicalRecord() {
        MedicalRecord medicalRecord =
                medicalRecordRepository.findByFirstNameAndLastName(
                        "John", "Boyd");

        assertNotNull(medicalRecord);

        medicalRecord.setBirthdate("02/02/1990");
        medicalRecord.setMedications(List.of("nouveauMedicament:50mg"));
        medicalRecord.setAllergies(List.of("nouvelleAllergie"));

        boolean updated = medicalRecordManagementService
                .updateMedicalRecord(medicalRecord);

        assertTrue(updated);

        MedicalRecord updatedRecord =
                medicalRecordRepository.findByFirstNameAndLastName(
                        "John", "Boyd");

        assertEquals("02/02/1990", updatedRecord.getBirthdate());
        assertEquals(List.of("nouveauMedicament:50mg"),
                updatedRecord.getMedications());
        assertEquals(List.of("nouvelleAllergie"),
                updatedRecord.getAllergies());
    }

    /**
     * Vérifie la suppression d'un dossier médical existant.
     */
    @Test
    void testDeleteMedicalRecord() {
        boolean deleted = medicalRecordManagementService
                .deleteMedicalRecord("John", "Boyd");

        assertTrue(deleted);

        assertNull(medicalRecordRepository.findByFirstNameAndLastName(
                "John", "Boyd"));
    }

    /**
     * Vérifie la modification d'un dossier inexistant.
     */
    @Test
    void testUpdateMedicalRecordInexistant() {
        MedicalRecord medicalRecord = new MedicalRecord(
                "Inconnu", "Personne", "01/01/2000",
                List.of(), List.of());

        boolean updated = medicalRecordManagementService
                .updateMedicalRecord(medicalRecord);

        assertFalse(updated);
    }

    /**
     * Vérifie la suppression d'un dossier inexistant.
     */
    @Test
    void testDeleteMedicalRecordInexistant() {
        boolean deleted = medicalRecordManagementService
                .deleteMedicalRecord("Inconnu", "Personne");

        assertFalse(deleted);
    }
}