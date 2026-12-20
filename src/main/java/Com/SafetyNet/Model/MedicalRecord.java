package Com.SafetyNet.Model;

import java.util.List;

/**
 * Représente le dossier médical d'une personne dans l'application SafetyNet.
 *
 * Cette classe contient la date de naissance, les traitements médicamenteux
 * et les allergies d'une personne.
 *
 * Les informations sont utilisées par les services pour calculer l'âge
 * des habitants et transmettre les informations médicales nécessaires
 * aux équipes de secours.
 */
public class MedicalRecord {

    /** Prénom de la personne à laquelle appartient le dossier médical. */
    private String firstName;

    /** Nom de famille de la personne à laquelle appartient le dossier médical. */
    private String lastName;

    /** Date de naissance au format MM/dd/yyyy. */
    private String birthdate;

    /**
     * Liste des médicaments pris par la personne.
     * Chaque élément peut contenir le nom du médicament et son dosage.
     */
    private List<String> medications;

    /** Liste des allergies connues de la personne. */
    private List<String> allergies;

    /**
     * Crée un dossier médical à partir des informations d'une personne.
     *
     * @param firstName prénom de la personne
     * @param lastName nom de famille de la personne
     * @param birthdate date de naissance au format MM/dd/yyyy
     * @param medications liste des médicaments et de leurs dosages
     * @param allergies liste des allergies connues
     */
    public MedicalRecord(String firstName, String lastName, String birthdate,
            List<String> medications, List<String> allergies) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthdate = birthdate;
        this.medications = medications;
        this.allergies = allergies;
    }

    /**
     * Retourne le prénom de la personne concernée.
     *
     * @return prénom de la personne
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Modifie le prénom de la personne concernée.
     *
     * @param firstName nouveau prénom
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Retourne le nom de famille de la personne concernée.
     *
     * @return nom de famille
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Modifie le nom de famille de la personne concernée.
     *
     * @param lastName nouveau nom de famille
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * Retourne la date de naissance de la personne.
     *
     * @return date de naissance au format MM/dd/yyyy
     */
    public String getBirthdate() {
        return birthdate;
    }

    /**
     * Modifie la date de naissance de la personne.
     *
     * @param birthdate nouvelle date de naissance au format MM/dd/yyyy
     */
    public void setBirthdate(String birthdate) {
        this.birthdate = birthdate;
    }

    /**
     * Retourne la liste des médicaments pris par la personne.
     *
     * @return liste des médicaments et de leurs dosages
     */
    public List<String> getMedications() {
        return medications;
    }

    /**
     * Modifie la liste des médicaments de la personne.
     *
     * @param medications nouvelle liste de médicaments
     */
    public void setMedications(List<String> medications) {
        this.medications = medications;
    }

    /**
     * Retourne la liste des allergies connues de la personne.
     *
     * @return liste des allergies
     */
    public List<String> getAllergies() {
        return allergies;
    }

    /**
     * Modifie la liste des allergies de la personne.
     *
     * @param allergies nouvelle liste d'allergies
     */
    public void setAllergies(List<String> allergies) {
        this.allergies = allergies;
    }
}
