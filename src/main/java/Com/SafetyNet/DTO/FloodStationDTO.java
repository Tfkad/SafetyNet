package Com.SafetyNet.DTO;

import java.util.List;

/**
 * DTO représentant un habitant dans la réponse de l'endpoint
 * GET /flood/stations.
 *
 * Il contient les informations personnelles et médicales
 * nécessaires à l'identification des habitants d'un foyer.
 */
public class FloodStationDTO {

    /** Prénom de la personne. */
    private String firstName;

    /** Nom de famille de la personne. */
    private String lastName;

    /** Âge de la personne. */
    private int age;

    /** Numéro de téléphone de la personne. */
    private String phone;

    /** Liste des médicaments pris par la personne. */
    private List<String> medications;

    /** Liste des allergies de la personne. */
    private List<String> allergies;

    /**
     * Construit un DTO représentant un habitant.
     *
     * @param firstName prénom
     * @param lastName nom de famille
     * @param age âge
     * @param phone numéro de téléphone
     * @param medications liste des médicaments
     * @param allergies liste des allergies
     */
    public FloodStationDTO(String firstName, String lastName, int age,
            String phone, List<String> medications, List<String> allergies) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.phone = phone;
        this.medications = medications;
        this.allergies = allergies;
    }

    /** @return prénom */
    public String getFirstName() {
        return firstName;
    }

    /** @return nom de famille */
    public String getLastName() {
        return lastName;
    }

    /** @return âge */
    public int getAge() {
        return age;
    }

    /** @return numéro de téléphone */
    public String getPhone() {
        return phone;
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