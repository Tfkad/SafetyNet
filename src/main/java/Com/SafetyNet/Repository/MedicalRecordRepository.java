package Com.SafetyNet.Repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import Com.SafetyNet.Model.MedicalRecord;

/**
 * Repository chargé de gérer les accès aux dossiers médicaux.
 *
 * Il centralise les recherches, les ajouts, les modifications
 * et les suppressions des dossiers médicaux.
 */
@Repository
public class MedicalRecordRepository {

    private final DataLoader dataLoader;

    /**
     * Constructeur du repository.
     *
     * @param dataLoader composant qui charge les données depuis data.json
     */
    public MedicalRecordRepository(DataLoader dataLoader) {
        this.dataLoader = dataLoader;
    }

    /**
     * Récupère tous les dossiers médicaux.
     *
     * @return la liste des dossiers médicaux
     */
    public List<MedicalRecord> findAll() {
        return dataLoader.getMedicalrecords();
    }

    /**
     * Recherche un dossier médical à partir du prénom et du nom.
     *
     * @param firstName prénom de la personne
     * @param lastName nom de la personne
     * @return le dossier trouvé ou null si aucun dossier ne correspond
     */
    public MedicalRecord findByFirstNameAndLastName(
            String firstName, String lastName) {

        return dataLoader.getMedicalrecords().stream()
                .filter(record ->
                        record.getFirstName().equalsIgnoreCase(firstName)
                        && record.getLastName().equalsIgnoreCase(lastName))
                .findFirst()
                .orElse(null);
    }

    /**
     * Ajoute un nouveau dossier médical.
     *
     * @param medicalRecord dossier médical à ajouter
     */
    public void save(MedicalRecord medicalRecord) {
        dataLoader.getMedicalrecords().add(medicalRecord);
    }

    /**
     * Modifie les informations d'un dossier médical existant.
     *
     * Le prénom et le nom servent à identifier le dossier
     * et ne sont donc pas modifiés.
     *
     * @param updatedRecord dossier contenant les nouvelles informations
     * @return true si le dossier a été trouvé et modifié, false sinon
     */
    public boolean update(MedicalRecord updatedRecord) {

        MedicalRecord existingRecord = findByFirstNameAndLastName(
                updatedRecord.getFirstName(),
                updatedRecord.getLastName());

        if (existingRecord == null) {
            return false;
        }

        existingRecord.setBirthdate(updatedRecord.getBirthdate());
        existingRecord.setMedications(updatedRecord.getMedications());
        existingRecord.setAllergies(updatedRecord.getAllergies());

        return true;
    }

    /**
     * Supprime un dossier médical à partir du prénom et du nom.
     *
     * @param firstName prénom de la personne
     * @param lastName nom de la personne
     * @return true si un dossier a été supprimé, false sinon
     */
    public boolean deleteByFirstNameAndLastName(
            String firstName, String lastName) {

        return dataLoader.getMedicalrecords().removeIf(record ->
                record.getFirstName().equalsIgnoreCase(firstName)
                && record.getLastName().equalsIgnoreCase(lastName));
    }
}