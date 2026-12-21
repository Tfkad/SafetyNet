package Com.SafetyNet.DTO;

/**
 * DTO représentant les informations d'une personne
 * retournées par l'endpoint GET /personInfo.
 *
 * Il contient les informations personnelles et médicales
 * d'une personne.
 */
public class PersonInfoDTO {

    private String firstName;
    private String lastName;
    private String address;
    private int age;
    private String email;
    private String[] medications;
    private String[] allergies;

    /**
     * Constructeur du DTO.
     *
     * @param firstName prénom
     * @param lastName nom
     * @param address adresse
     * @param age âge
     * @param email adresse e-mail
     * @param medications liste des médicaments
     * @param allergies liste des allergies
     */
    public PersonInfoDTO(
            String firstName,
            String lastName,
            String address,
            int age,
            String email,
            String[] medications,
            String[] allergies) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.age = age;
        this.email = email;
        this.medications = medications;
        this.allergies = allergies;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getAddress() {
        return address;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

    public String[] getMedications() {
        return medications;
    }

    public String[] getAllergies() {
        return allergies;
    }
}