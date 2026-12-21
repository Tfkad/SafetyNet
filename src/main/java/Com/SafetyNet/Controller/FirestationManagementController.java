package Com.SafetyNet.Controller;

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
        firestationManagementService.addFirestation(firestation);
        return ResponseEntity.status(HttpStatus.CREATED).build();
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

        boolean updated = firestationManagementService.updateFirestation(
                address, station);

        if (!updated) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().build();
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

        if ((address == null || address.isBlank())
                == (station == null || station.isBlank())) {
            return ResponseEntity.badRequest().build();
        }

        boolean deleted;

        if (address != null && !address.isBlank()) {
            deleted = firestationManagementService
                    .deleteFirestationByAddress(address);
        } else {
            deleted = firestationManagementService
                    .deleteFirestationByStation(station);
        }

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().build();
    }
}