package Com.SafetyNet.DTO;

import java.util.List;

/**
 * DTO représentant un habitant concerné par un incendie.
 *
 * Il contient les informations personnelles et médicales
 * nécessaires à la réponse de l'endpoint GET /fire.
 */
public class FirePersonDTO {

    /** Prénom de la personne. */
    private String firstName;

    /** Nom de famille de la personne. */
    private String lastName;

    /** Numéro de téléphone de la personne. */
    private String phone;

    /** Âge de la personne. */
    private int age;

    /** Liste des médicaments pris par la personne. */
    private List<String> medications;

    /** Liste des allergies de la personne. */
    private List<String> allergies;

    /**
     * Construit un DTO contenant les informations d'un habitant.
     *
     * @param firstName prénom de la personne
     * @param lastName nom de famille
     * @param phone numéro de téléphone
     * @param age âge de la personne
     * @param medications liste des médicaments
     * @param allergies liste des allergies
     */
    public FirePersonDTO(String firstName, String lastName, String phone,
            int age, List<String> medications, List<String> allergies) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.age = age;
        this.medications = medications;
        this.allergies = allergies;
    }

    /** @return prénom de la personne */
    public String getFirstName() {
        return firstName;
    }

    /** @return nom de famille */
    public String getLastName() {
        return lastName;
    }

    /** @return numéro de téléphone */
    public String getPhone() {
        return phone;
    }

    /** @return âge de la personne */
    public int getAge() {
        return age;
    }

    /** @return liste des médicaments */
    public List<String> getMedications() {
        return medications;
    }

    /** @return liste des allergies */
    public List<String> getAllergies() {
        return allergies;
    }
}
