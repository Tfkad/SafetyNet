package Com.SafetyNet.Model;

/**
 * Représente une personne enregistrée dans les données de SafetyNet.
 *
 * Cette classe contient les informations personnelles et les coordonnées
 * d'un habitant. Ces informations sont utilisées par les différents services
 * pour identifier les personnes et retrouver leur adresse ou leur numéro
 * de téléphone.
 *
 * Une personne est notamment identifiée par son prénom et son nom.
 */
public class Person {

    /** Prénom de la personne. */
    private String firstName;

    /** Nom de famille de la personne. */
    private String lastName;

    /** Adresse du domicile de la personne. */
    private String address;

    /** Ville dans laquelle réside la personne. */
    private String city;

    /** Code postal du domicile de la personne. */
    private String zip;

    /** Numéro de téléphone de la personne. */
    private String phone;

    /** Adresse électronique de la personne. */
    private String email;

    /**
     * Crée une personne à partir de ses informations personnelles
     * et de ses coordonnées.
     *
     * @param firstName prénom de la personne
     * @param lastName nom de famille de la personne
     * @param address adresse du domicile
     * @param city ville de résidence
     * @param zip code postal
     * @param phone numéro de téléphone
     * @param email adresse électronique
     */
    public Person(String firstName, String lastName, String address,
            String city, String zip, String phone, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.city = city;
        this.zip = zip;
        this.phone = phone;
        this.email = email;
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
     * Modifie le prénom de la personne.
     *
     * @param firstName nouveau prénom
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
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
     * Modifie le nom de famille de la personne.
     *
     * @param lastName nouveau nom de famille
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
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
     * Modifie l'adresse du domicile de la personne.
     *
     * @param address nouvelle adresse
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Retourne la ville de résidence de la personne.
     *
     * @return ville de résidence
     */
    public String getCity() {
        return city;
    }

    /**
     * Modifie la ville de résidence de la personne.
     *
     * @param city nouvelle ville
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Retourne le code postal du domicile de la personne.
     *
     * @return code postal
     */
    public String getZip() {
        return zip;
    }

    /**
     * Modifie le code postal du domicile de la personne.
     *
     * @param zip nouveau code postal
     */
    public void setZip(String zip) {
        this.zip = zip;
    }

    /**
     * Retourne le numéro de téléphone de la personne.
     *
     * @return numéro de téléphone
     */
    public String getPhone() {
        return phone;
    }

    /**
     * Modifie le numéro de téléphone de la personne.
     *
     * @param phone nouveau numéro de téléphone
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }

    /**
     * Retourne l'adresse électronique de la personne.
     *
     * @return adresse électronique
     */
    public String getEmail() {
        return email;
    }

    /**
     * Modifie l'adresse électronique de la personne.
     *
     * @param email nouvelle adresse électronique
     */
    public void setEmail(String email) {
        this.email = email;
    }
}
