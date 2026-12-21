package Com.SafetyNet.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Com.SafetyNet.Model.MedicalRecord;
import Com.SafetyNet.Service.MedicalRecordManagementService;

/**
 * Contrôleur chargé de gérer les opérations CRUD sur les dossiers médicaux.
 *
 * Il expose les routes permettant d'ajouter, de modifier
 * et de supprimer un dossier médical.
 */
@RestController
public class MedicalRecordManagementController {

    private final MedicalRecordManagementService medicalRecordManagementService;

    /**
     * Constructeur permettant d'injecter le service.
     *
     * @param medicalRecordManagementService service de gestion des dossiers médicaux
     */
    public MedicalRecordManagementController(
            MedicalRecordManagementService medicalRecordManagementService) {
        this.medicalRecordManagementService = medicalRecordManagementService;
    }

    /**
     * Ajoute un nouveau dossier médical.
     *
     * @param medicalRecord dossier médical à ajouter
     * @return réponse HTTP 201 CREATED
     */
    @PostMapping("/medicalRecord")
    public ResponseEntity<Void> addMedicalRecord(
            @RequestBody MedicalRecord medicalRecord) {
        medicalRecordManagementService.addMedicalRecord(medicalRecord);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    /**
     * Modifie un dossier médical existant.
     *
     * @param medicalRecord dossier contenant les nouvelles informations
     * @return réponse HTTP 200 OK ou 404 NOT FOUND
     */
    @PutMapping("/medicalRecord")
    public ResponseEntity<Void> updateMedicalRecord(
            @RequestBody MedicalRecord medicalRecord) {

        boolean updated = medicalRecordManagementService
                .updateMedicalRecord(medicalRecord);

        if (!updated) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().build();
    }

    /**
     * Supprime un dossier médical à partir du prénom et du nom.
     *
     * @param firstName prénom de la personne
     * @param lastName nom de la personne
     * @return réponse HTTP 200 OK ou 404 NOT FOUND
     */
    @DeleteMapping("/medicalRecord")
    public ResponseEntity<Void> deleteMedicalRecord(
            @RequestParam String firstName,
            @RequestParam String lastName) {

        boolean deleted = medicalRecordManagementService
                .deleteMedicalRecord(firstName, lastName);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().build();
    }
}