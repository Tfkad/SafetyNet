package Com.SafetyNet.Model;

import java.util.List;

/**
 * Classe utilisée pour représenter la structure globale du fichier data.json.
 *
 * Le fichier JSON contient trois collections principales :
 * les personnes, les correspondances entre les adresses et les casernes,
 * ainsi que les dossiers médicaux.
 *
 * Jackson utilise cette classe pour convertir automatiquement
 * les différentes propriétés du fichier JSON en listes d'objets Java.
 *
 * Cette classe sert principalement de conteneur lors du chargement
 * des données par DataLoader.
 */
public class DataWrapper {

    /** Liste des personnes présentes dans le fichier JSON. */
    private List<Person> persons;

    /** Liste des correspondances entre les adresses et les casernes. */
    private List<Firestation> firestations;

    /** Liste des dossiers médicaux présents dans le fichier JSON. */
    private List<MedicalRecord> medicalrecords;

    /**
     * Retourne la liste des personnes chargées depuis le fichier JSON.
     *
     * @return liste des personnes
     */
    public List<Person> getPersons() {
        return persons;
    }

    /**
     * Définit la liste des personnes lors de la conversion du JSON.
     *
     * @param persons liste des personnes à enregistrer
     */
    public void setPersons(List<Person> persons) {
        this.persons = persons;
    }

    /**
     * Retourne la liste des correspondances entre les adresses
     * et les casernes.
     *
     * @return liste des correspondances entre adresses et casernes
     */
    public List<Firestation> getFirestations() {
        return firestations;
    }

    /**
     * Définit la liste des correspondances entre les adresses
     * et les casernes lors de la conversion du JSON.
     *
     * @param firestations liste des correspondances à enregistrer
     */
    public void setFirestations(List<Firestation> firestations) {
        this.firestations = firestations;
    }

    /**
     * Retourne la liste des dossiers médicaux chargés depuis le JSON.
     *
     * @return liste des dossiers médicaux
     */
    public List<MedicalRecord> getMedicalrecords() {
        return medicalrecords;
    }

    /**
     * Définit la liste des dossiers médicaux lors de la conversion du JSON.
     *
     * @param medicalrecords liste des dossiers médicaux à enregistrer
     */
    public void setMedicalrecords(List<MedicalRecord> medicalrecords) {
        this.medicalrecords = medicalrecords;
    }
}
