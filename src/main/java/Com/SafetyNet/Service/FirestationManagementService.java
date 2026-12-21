package Com.SafetyNet.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import Com.SafetyNet.Model.Firestation;
import Com.SafetyNet.Repository.FirestationRepository;

/**
 * Service chargé de gérer les opérations CRUD sur les correspondances
 * entre les adresses et les casernes.
 *
 * Il délègue les opérations d'ajout, de modification et de suppression
 * au FirestationRepository.
 */
@Service
public class FirestationManagementService {

    private static final Logger logger =
            LoggerFactory.getLogger(FirestationManagementService.class);

    private final FirestationRepository firestationRepository;

    /**
     * Constructeur permettant d'injecter le repository.
     *
     * @param firestationRepository repository des casernes
     */
    public FirestationManagementService(
            FirestationRepository firestationRepository) {
        this.firestationRepository = firestationRepository;
    }

    /**
     * Ajoute une nouvelle correspondance adresse/caserne.
     *
     * @param firestation correspondance à ajouter
     */
    public void addFirestation(Firestation firestation) {
        logger.info("Demande d'ajout d'une correspondance : adresse {}, caserne {}",
                firestation.getAddress(), firestation.getStation());

        try {
            firestationRepository.save(firestation);

            logger.info("Correspondance ajoutée avec succès : adresse {}, caserne {}",
                    firestation.getAddress(), firestation.getStation());

        } catch (Exception e) {
            logger.error("Erreur lors de l'ajout de la correspondance : adresse {}",
                    firestation.getAddress(), e);
            throw e;
        }
    }

    /**
     * Modifie le numéro de caserne associé à une adresse.
     *
     * @param address adresse concernée
     * @param stationNumber nouveau numéro de caserne
     * @return true si la modification a été effectuée
     */
    public boolean updateFirestation(String address, String stationNumber) {
        logger.info("Demande de modification de la caserne pour l'adresse {}",
                address);

        try {
            boolean updated = firestationRepository.updateStationByAddress(
                    address, stationNumber);

            if (updated) {
                logger.info("Caserne modifiée pour l'adresse {} : nouveau numéro {}",
                        address, stationNumber);
            } else {
                logger.debug("Aucune correspondance trouvée pour l'adresse {}",
                        address);
            }

            return updated;

        } catch (Exception e) {
            logger.error("Erreur lors de la modification de la caserne pour l'adresse {}",
                    address, e);
            throw e;
        }
    }

    /**
     * Supprime les correspondances associées à une adresse.
     *
     * @param address adresse concernée
     * @return true si au moins une correspondance a été supprimée
     */
    public boolean deleteFirestationByAddress(String address) {
        logger.info("Demande de suppression des correspondances pour l'adresse {}",
                address);

        try {
            boolean deleted = firestationRepository.deleteByAddress(address);

            if (deleted) {
                logger.info("Correspondances supprimées pour l'adresse {}", address);
            } else {
                logger.debug("Aucune correspondance à supprimer pour l'adresse {}",
                        address);
            }

            return deleted;

        } catch (Exception e) {
            logger.error("Erreur lors de la suppression des correspondances pour l'adresse {}",
                    address, e);
            throw e;
        }
    }

    /**
     * Supprime les correspondances associées à un numéro de caserne.
     *
     * @param stationNumber numéro de caserne concerné
     * @return true si au moins une correspondance a été supprimée
     */
    public boolean deleteFirestationByStation(String stationNumber) {
        logger.info("Demande de suppression des correspondances pour la caserne {}",
                stationNumber);

        try {
            boolean deleted = firestationRepository.deleteByStation(stationNumber);

            if (deleted) {
                logger.info("Correspondances supprimées pour la caserne {}",
                        stationNumber);
            } else {
                logger.debug("Aucune correspondance à supprimer pour la caserne {}",
                        stationNumber);
            }

            return deleted;

        } catch (Exception e) {
            logger.error("Erreur lors de la suppression des correspondances pour la caserne {}",
                    stationNumber, e);
            throw e;
        }
    }
}