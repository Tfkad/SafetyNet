package Com.SafetyNet.Model;

/**
 * Représente une correspondance entre une adresse et une caserne
 * de pompiers dans l'application SafetyNet.
 *
 * Cette classe permet de déterminer quelle caserne dessert
 * une adresse donnée. Elle est notamment utilisée par les services
 * qui recherchent les habitants couverts par une caserne.
 */
public class Firestation {

    /** Adresse desservie par la caserne. */
    private String address;

    /** Numéro de la caserne associée à cette adresse. */
    private String station;

    /**
     * Crée une correspondance entre une adresse et un numéro de caserne.
     *
     * @param address adresse desservie
     * @param station numéro de la caserne associée
     */
    public Firestation(String address, String station) {
        this.address = address;
        this.station = station;
    }

    /**
     * Retourne l'adresse desservie par la caserne.
     *
     * @return adresse concernée
     */
    public String getAddress() {
        return address;
    }

    /**
     * Modifie l'adresse associée à cette correspondance.
     *
     * @param address nouvelle adresse
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Retourne le numéro de la caserne associée à l'adresse.
     *
     * @return numéro de la caserne
     */
    public String getStation() {
        return station;
    }

    /**
     * Modifie le numéro de la caserne associée à l'adresse.
     *
     * @param station nouveau numéro de caserne
     */
    public void setStation(String station) {
        this.station = station;
    }
}
