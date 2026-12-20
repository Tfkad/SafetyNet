package Com.SafetyNet.DTO;

import java.util.List;

/**
 * DTO représentant un enfant identifié à une adresse
 * ainsi que les autres membres de son foyer.
 *
 * Cette classe permet de structurer les informations
 * retournées par l'endpoint /childAlert.
 */
public class ChildAlertDTO {

    private String firstName;
    private String lastName;
    private int age;
    private List<String> otherPersons;

    /**
     * Constructeur du DTO ChildAlert.
     *
     * @param firstName prénom de l'enfant
     * @param lastName nom de l'enfant
     * @param age âge de l'enfant
     * @param otherPersons autres membres du foyer
     */
    public ChildAlertDTO(String firstName, String lastName,
            int age, List<String> otherPersons) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.otherPersons = otherPersons;
    }

    /**
     * Récupère le prénom de l'enfant.
     *
     * @return prénom de l'enfant
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Récupère le nom de l'enfant.
     *
     * @return nom de l'enfant
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Récupère l'âge de l'enfant.
     *
     * @return âge de l'enfant
     */
    public int getAge() {
        return age;
    }

    /**
     * Récupère les autres membres du foyer.
     *
     * @return liste des autres membres du foyer
     */
    public List<String> getOtherPersons() {
        return otherPersons;
    }
}
