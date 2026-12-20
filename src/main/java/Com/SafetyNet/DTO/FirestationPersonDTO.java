package Com.SafetyNet.DTO;

/**
 * Objet de transfert de données (DTO) représentant une personne
 * dans la réponse de l'endpoint GET /firestation.
 *
 * Cette classe permet de sélectionner uniquement les informations
 * personnelles nécessaires à cet endpoint, sans exposer l'ensemble
 * des propriétés de la classe Person.
 *
 * Les informations transmises sont le prénom, le nom, l'adresse
 * et le numéro de téléphone de la personne.
 *
 * Ce DTO permet ainsi de séparer les données internes de l'application
 * des données exposées dans les réponses de l'API.
 */
public class FirestationPersonDTO {

    /** Prénom de la personne. */
    private String firstName;

    /** Nom de famille de la personne. */
    private String lastName;

    /** Adresse du domicile de la personne. */
    private String address;

    /** Numéro de téléphone de la personne. */
    private String phone;

    /**
     * Construit un objet DTO contenant les informations nécessaires
     * à la réponse de l'endpoint GET /firestation.
     *
     * @param firstName prénom de la personne
     * @param lastName nom de famille de la personne
     * @param address adresse du domicile
     * @param phone numéro de téléphone
     */
    public FirestationPersonDTO(String firstName, String lastName,
            String address, String phone) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.phone = phone;
    }

    /**
     * Retourne le prénom de la personne.
     *
     * @return prénom de la personne
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Retourne le nom de famille de la personne.
     *
     * @return nom de famille
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Retourne l'adresse du domicile de la personne.
     *
     * @return adresse du domicile
     */
    public String getAddress() {
        return address;
    }

    /**
     * Retourne le numéro de téléphone de la personne.
     *
     * @return numéro de téléphone
     */
    public String getPhone() {
        return phone;
    }
}
