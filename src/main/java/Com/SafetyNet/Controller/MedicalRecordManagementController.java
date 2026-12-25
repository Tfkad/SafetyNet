package Com.SafetyNet.Controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

    // Logger utilisé pour tracer les requêtes et les traitements.
    private static final Logger logger =
            LoggerFactory.getLogger(MedicalRecordManagementController.class);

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

        logger.info("Requête reçue : POST /medicalRecord");

        try {
            logger.debug("Ajout du dossier médical de {} {}",
                    medicalRecord.getFirstName(),
                    medicalRecord.getLastName());

            medicalRecordManagementService.addMedicalRecord(medicalRecord);

            logger.info("Dossier médical de {} {} ajouté avec succès",
                    medicalRecord.getFirstName(),
                    medicalRecord.getLastName());

            return ResponseEntity.status(HttpStatus.CREATED).build();

        } catch (RuntimeException e) {
            logger.error("Erreur lors de l'ajout du dossier médical de {} {}",
                    medicalRecord.getFirstName(),
                    medicalRecord.getLastName(), e);
            throw e;
        }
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

        logger.info("Requête reçue : PUT /medicalRecord");

        try {
            logger.debug("Modification du dossier médical de {} {}",
                    medicalRecord.getFirstName(),
                    medicalRecord.getLastName());

            boolean updated = medicalRecordManagementService
                    .updateMedicalRecord(medicalRecord);

            if (!updated) {
                logger.info("Modification impossible : dossier médical de {} {} introuvable",
                        medicalRecord.getFirstName(),
                        medicalRecord.getLastName());

                return ResponseEntity.notFound().build();
            }

            logger.info("Dossier médical de {} {} modifié avec succès",
                    medicalRecord.getFirstName(),
                    medicalRecord.getLastName());

            return ResponseEntity.ok().build();

        } catch (RuntimeException e) {
            logger.error("Erreur lors de la modification du dossier médical de {} {}",
                    medicalRecord.getFirstName(),
                    medicalRecord.getLastName(), e);
            throw e;
        }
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

        logger.info("Requête reçue : DELETE /medicalRecord?firstName={}&lastName={}",
                firstName, lastName);

        try {
            logger.debug("Suppression du dossier médical de {} {}",
                    firstName, lastName);

            boolean deleted = medicalRecordManagementService
                    .deleteMedicalRecord(firstName, lastName);

            if (!deleted) {
                logger.info("Suppression impossible : dossier médical de {} {} introuvable",
                        firstName, lastName);

                return ResponseEntity.notFound().build();
            }

            logger.info("Dossier médical de {} {} supprimé avec succès",
                    firstName, lastName);

            return ResponseEntity.ok().build();

        } catch (RuntimeException e) {
            logger.error("Erreur lors de la suppression du dossier médical de {} {}",
                    firstName, lastName, e);
            throw e;
        }
    }
}