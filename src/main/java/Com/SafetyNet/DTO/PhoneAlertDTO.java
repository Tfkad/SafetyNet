package Com.SafetyNet.DTO;

/**
 * DTO représentant les informations retournées
 * par l'endpoint /phoneAlert.
 *
 * Il contient le numéro de téléphone des habitants
 * d'une adresse couverte par une caserne.
 */
public class PhoneAlertDTO {

    private String phone;

    /**
     * Constructeur du DTO PhoneAlert.
     *
     * @param phone numéro de téléphone de la personne
     */
    public PhoneAlertDTO(String phone) {
        this.phone = phone;
    }

    /**
     * Récupère le numéro de téléphone.
     *
     * @return numéro de téléphone
     */
    public String getPhone() {
        return phone;
    }
}