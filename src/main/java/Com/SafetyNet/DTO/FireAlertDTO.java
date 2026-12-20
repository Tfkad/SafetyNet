package Com.SafetyNet.DTO;

import java.util.List;

/**
 * DTO représentant la réponse complète de l'endpoint GET /fire.
 *
 * Il regroupe le numéro de la caserne desservant l'adresse
 * et les informations personnelles et médicales des habitants.
 */
public class FireAlertDTO {

    /** Numéro de la caserne desservant l'adresse. */
    private String stationNumber;

    /** Liste des habitants concernés par l'incendie. */
    private List<FirePersonDTO> persons;

    /**
     * Construit la réponse de l'endpoint GET /fire.
     *
     * @param stationNumber numéro de la caserne
     * @param persons liste des habitants
     */
    public FireAlertDTO(String stationNumber, List<FirePersonDTO> persons) {
        this.stationNumber = stationNumber;
        this.persons = persons;
    }

    /**
     * Retourne le numéro de la caserne.
     *
     * @return numéro de la caserne
     */
    public String getStationNumber() {
        return stationNumber;
    }

    /**
     * Retourne la liste des habitants.
     *
     * @return liste des habitants sous forme de DTO
     */
    public List<FirePersonDTO> getPersons() {
        return persons;
    }
}
