package Com.SafetyNet.Repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import Com.SafetyNet.Model.Firestation;

/**
 * Repository chargé de gérer les accès aux données des casernes.
 *
 * Il centralise les recherches, les ajouts, les modifications
 * et les suppressions des correspondances entre adresses et casernes.
 */
@Repository
public class FirestationRepository {

    /**
     * Composant permettant d'accéder aux données chargées
     * depuis le fichier JSON.
     */
    private final DataLoader dataLoader;

    /**
     * Constructeur permettant d'injecter DataLoader.
     *
     * @param dataLoader composant de chargement des données
     */
    public FirestationRepository(DataLoader dataLoader) {
        this.dataLoader = dataLoader;
    }

    /**
     * Récupère toutes les correspondances adresse/caserne.
     *
     * @return liste des correspondances
     */
    public List<Firestation> findAll() {
        return dataLoader.getFirestations();
    }

    /**
     * Recherche les casernes associées à une adresse.
     *
     * @param address adresse recherchée
     * @return liste des correspondances trouvées
     */
    public List<Firestation> findByAddress(String address) {
        return dataLoader.getFirestations().stream()
                .filter(firestation ->
                        firestation.getAddress().equalsIgnoreCase(address))
                .toList();
    }

    /**
     * Recherche les adresses desservies par un numéro de caserne.
     *
     * @param stationNumber numéro de caserne recherché
     * @return liste des adresses desservies
     */
    public List<String> findAddressesByStation(String stationNumber) {
        return dataLoader.getFirestations().stream()
                .filter(firestation ->
                        firestation.getStation().equals(stationNumber))
                .map(Firestation::getAddress)
                .toList();
    }

    /**
     * Ajoute une nouvelle correspondance adresse/caserne.
     *
     * @param firestation correspondance à ajouter
     */
    public void save(Firestation firestation) {
        dataLoader.getFirestations().add(firestation);
    }

    /**
     * Modifie le numéro de caserne associé à une adresse.
     *
     * @param address adresse concernée
     * @param stationNumber nouveau numéro de caserne
     * @return true si une correspondance a été modifiée,
     *         false si aucune correspondance n'a été trouvée
     */
    public boolean updateStationByAddress(
            String address, String stationNumber) {

        List<Firestation> firestations = findByAddress(address);

        if (firestations.isEmpty()) {
            return false;
        }

        firestations.forEach(firestation ->
                firestation.setStation(stationNumber));

        return true;
    }

    /**
     * Supprime les correspondances associées à une adresse.
     *
     * @param address adresse concernée
     * @return true si au moins une correspondance a été supprimée
     */
    public boolean deleteByAddress(String address) {
        return dataLoader.getFirestations().removeIf(firestation ->
                firestation.getAddress().equalsIgnoreCase(address));
    }

    /**
     * Supprime les correspondances associées à un numéro de caserne.
     *
     * @param stationNumber numéro de caserne concerné
     * @return true si au moins une correspondance a été supprimée
     */
    public boolean deleteByStation(String stationNumber) {
        return dataLoader.getFirestations().removeIf(firestation ->
                firestation.getStation().equals(stationNumber));
    }
}
