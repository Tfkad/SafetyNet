package Com.SafetyNet.Controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Com.SafetyNet.Model.Firestation;
import Com.SafetyNet.Service.FirestationManagementService;

/**
 * Contrôleur chargé de gérer les opérations CRUD sur les casernes.
 *
 * Il expose les routes permettant d'ajouter, de modifier
 * et de supprimer les correspondances entre adresses et casernes.
 */
@RestController
public class FirestationManagementController {

    // Logger utilisé pour tracer les requêtes et les traitements.
    private static final Logger logger =
            LoggerFactory.getLogger(FirestationManagementController.class);

    private final FirestationManagementService firestationManagementService;

    /**
     * Constructeur permettant d'injecter le service.
     *
     * @param firestationManagementService service de gestion des casernes
     */
    public FirestationManagementController(
            FirestationManagementService firestationManagementService) {
        this.firestationManagementService = firestationManagementService;
    }

    /**
     * Ajoute une nouvelle correspondance adresse/caserne.
     *
     * @param firestation correspondance à ajouter
     * @return réponse HTTP 201 CREATED
     */
    @PostMapping("/firestation")
    public ResponseEntity<Void> addFirestation(
            @RequestBody Firestation firestation) {

        logger.info("Requête reçue : POST /firestation");

        try {
            logger.debug("Ajout de la correspondance adresse {} / caserne {}",
                    firestation.getAddress(), firestation.getStation());

            firestationManagementService.addFirestation(firestation);

            logger.info("Correspondance adresse {} / caserne {} ajoutée avec succès",
                    firestation.getAddress(), firestation.getStation());

            return ResponseEntity.status(HttpStatus.CREATED).build();

        } catch (RuntimeException e) {
            logger.error("Erreur lors de l'ajout de la correspondance adresse {} / caserne {}",
                    firestation.getAddress(), firestation.getStation(), e);
            throw e;
        }
    }

    /**
     * Modifie le numéro de caserne associé à une adresse.
     *
     * @param address adresse concernée
     * @param station nouveau numéro de caserne
     * @return réponse HTTP 200 OK ou 404 NOT FOUND
     */
    @PutMapping("/firestation")
    public ResponseEntity<Void> updateFirestation(
            @RequestParam String address,
            @RequestParam String station) {

        logger.info("Requête reçue : PUT /firestation?address={}&station={}",
                address, station);

        try {
            logger.debug("Modification de la caserne associée à l'adresse {}",
                    address);

            boolean updated = firestationManagementService.updateFirestation(
                    address, station);

            if (!updated) {
                logger.info("Modification impossible : aucune correspondance trouvée pour l'adresse {}",
                        address);

                return ResponseEntity.notFound().build();
            }

            logger.info("Caserne de l'adresse {} modifiée avec succès : {}",
                    address, station);

            return ResponseEntity.ok().build();

        } catch (RuntimeException e) {
            logger.error("Erreur lors de la modification de la caserne pour l'adresse {}",
                    address, e);
            throw e;
        }
    }

    /**
     * Supprime les correspondances par adresse ou par numéro de caserne.
     *
     * Un seul des deux paramètres doit être fourni.
     *
     * @param address adresse concernée (facultative)
     * @param station numéro de caserne concerné (facultatif)
     * @return réponse HTTP 200 OK, 400 BAD REQUEST ou 404 NOT FOUND
     */
    @DeleteMapping("/firestation")
    public ResponseEntity<Void> deleteFirestation(
            @RequestParam(required = false) String address,
            @RequestParam(required = false) String station) {

        logger.info("Requête reçue : DELETE /firestation?address={}&station={}",
                address, station);

        try {
            // Vérification : un seul paramètre doit être renseigné.
            if ((address == null || address.isBlank())
                    == (station == null || station.isBlank())) {

                logger.warn("Suppression refusée : fournir une adresse OU un numéro de caserne, mais pas les deux");

                return ResponseEntity.badRequest().build();
            }

            boolean deleted;

            if (address != null && !address.isBlank()) {

                logger.debug("Suppression de la correspondance par adresse : {}",
                        address);

                deleted = firestationManagementService
                        .deleteFirestationByAddress(address);

            } else {

                logger.debug("Suppression des correspondances par numéro de caserne : {}",
                        station);

                deleted = firestationManagementService
                        .deleteFirestationByStation(station);
            }

            if (!deleted) {
                logger.info("Suppression impossible : aucune correspondance trouvée");

                return ResponseEntity.notFound().build();
            }

            logger.info("Correspondance de caserne supprimée avec succès");

            return ResponseEntity.ok().build();

        } catch (RuntimeException e) {
            logger.error("Erreur lors de la suppression d'une correspondance de caserne",
                    e);
            throw e;
        }
    }
}