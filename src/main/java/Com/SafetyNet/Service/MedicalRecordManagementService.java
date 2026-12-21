package Com.SafetyNet.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import Com.SafetyNet.Model.MedicalRecord;
import Com.SafetyNet.Repository.MedicalRecordRepository;

/**
 * Service chargé de gérer les opérations CRUD sur les dossiers médicaux.
 *
 * Il délègue les opérations d'ajout, de modification et de suppression
 * au MedicalRecordRepository.
 */
@Service
public class MedicalRecordManagementService {

    private static final Logger logger =
            LoggerFactory.getLogger(MedicalRecordManagementService.class);

    private final MedicalRecordRepository medicalRecordRepository;

    /**
     * Constructeur permettant d'injecter le repository.
     *
     * @param medicalRecordRepository repository des dossiers médicaux
     */
    public MedicalRecordManagementService(
            MedicalRecordRepository medicalRecordRepository) {
        this.medicalRecordRepository = medicalRecordRepository;
    }

    /**
     * Ajoute un nouveau dossier médical.
     *
     * @param medicalRecord dossier médical à ajouter
     */
    public void addMedicalRecord(MedicalRecord medicalRecord) {
        logger.info("Demande d'ajout du dossier médical de {} {}",
                medicalRecord.getFirstName(), medicalRecord.getLastName());

        try {
            medicalRecordRepository.save(medicalRecord);

            logger.info("Dossier médical ajouté avec succès pour {} {}",
                    medicalRecord.getFirstName(), medicalRecord.getLastName());

        } catch (Exception e) {
            logger.error("Erreur lors de l'ajout du dossier médical de {} {}",
                    medicalRecord.getFirstName(), medicalRecord.getLastName(), e);
            throw e;
        }
    }

    /**
     * Modifie un dossier médical existant.
     *
     * @param medicalRecord dossier contenant les nouvelles informations
     * @return true si le dossier a été modifié, false s'il n'existe pas
     */
    public boolean updateMedicalRecord(MedicalRecord medicalRecord) {
        logger.info("Demande de modification du dossier médical de {} {}",
                medicalRecord.getFirstName(), medicalRecord.getLastName());

        try {
            boolean updated = medicalRecordRepository.update(medicalRecord);

            if (updated) {
                logger.info("Dossier médical modifié avec succès pour {} {}",
                        medicalRecord.getFirstName(), medicalRecord.getLastName());
            } else {
                logger.debug("Dossier médical introuvable pour {} {}",
                        medicalRecord.getFirstName(), medicalRecord.getLastName());
            }

            return updated;

        } catch (Exception e) {
            logger.error("Erreur lors de la modification du dossier médical de {} {}",
                    medicalRecord.getFirstName(), medicalRecord.getLastName(), e);
            throw e;
        }
    }

    /**
     * Supprime un dossier médical à partir du prénom et du nom.
     *
     * @param firstName prénom de la personne
     * @param lastName nom de la personne
     * @return true si le dossier a été supprimé, false sinon
     */
    public boolean deleteMedicalRecord(String firstName, String lastName) {
        logger.info("Demande de suppression du dossier médical de {} {}",
                firstName, lastName);

        try {
            boolean deleted =
                    medicalRecordRepository.deleteByFirstNameAndLastName(
                            firstName, lastName);

            if (deleted) {
                logger.info("Dossier médical supprimé avec succès pour {} {}",
                        firstName, lastName);
            } else {
                logger.debug("Dossier médical introuvable pour {} {}",
                        firstName, lastName);
            }

            return deleted;

        } catch (Exception e) {
            logger.error("Erreur lors de la suppression du dossier médical de {} {}",
                    firstName, lastName, e);
            throw e;
        }
    }
}