package Com.SafetyNet.DTO;

import java.util.List;

/**
 * DTO représentant un foyer dans la réponse de l'endpoint
 * GET /flood/stations.
 *
 * Il regroupe une adresse et les habitants qui y résident,
 * avec leurs informations personnelles et médicales.
 */
public class FloodAddressDTO {

    /** Adresse du foyer. */
    private String address;

    /** Liste des habitants du foyer. */
    private List<FloodStationDTO> persons;

    /**
     * Construit un DTO représentant un foyer.
     *
     * @param address adresse du foyer
     * @param persons liste des habitants
     */
    public FloodAddressDTO(String address, List<FloodStationDTO> persons) {
        this.address = address;
        this.persons = persons;
    }

    /**
     * Retourne l'adresse du foyer.
     *
     * @return adresse du foyer
     */
    public String getAddress() {
        return address;
    }

    /**
     * Retourne la liste des habitants.
     *
     * @return habitants du foyer
     */
    public List<FloodStationDTO> getPersons() {
        return persons;
    }
}