package Com.SafetyNet.Service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import Com.SafetyNet.Model.Person;
import Com.SafetyNet.Repository.FirestationRepository;
import Com.SafetyNet.Repository.PersonRepository;

/**
 * Service chargé de gérer les alertes téléphoniques.
 *
 * Il récupère les numéros de téléphone des personnes
 * habitant dans les logements desservis par une caserne.
 */
@Service
public class PhoneAlertService {

    private static final Logger logger =
            LoggerFactory.getLogger(PhoneAlertService.class);

    private final FirestationRepository firestationRepository;
    private final PersonRepository personRepository;

    /**
     * Initialise le service avec les repositories nécessaires.
     *
     * @param firestationRepository accès aux données des casernes
     * @param personRepository accès aux données des personnes
     */
    public PhoneAlertService(
            FirestationRepository firestationRepository,
            PersonRepository personRepository) {

        this.firestationRepository = firestationRepository;
        this.personRepository = personRepository;
    }

    /**
     * Récupère les numéros de téléphone des habitants
     * desservis par une caserne.
     *
     * @param station numéro de la caserne
     * @return liste des numéros de téléphone
     */
    public List<String> getTelephonesParCaserne(String station) {

        logger.info("Début de la recherche des téléphones pour la caserne {}.",
                station);

        try {
            List<String> adresses =
                    firestationRepository.findAddressesByStation(station);

            logger.debug("{} adresse(s) desservie(s) par la caserne {}.",
                    adresses.size(), station);

            List<String> telephones = adresses.stream()
                    .flatMap(address ->
                            personRepository.findByAddress(address).stream())
                    .map(Person::getPhone)
                    .filter(phone -> phone != null && !phone.isBlank())
                    .distinct()
                    .toList();

            logger.info("Recherche terminée pour la caserne {} : {} numéro(s) trouvé(s).",
                    station, telephones.size());

            return telephones;

        } catch (Exception exception) {
            logger.error("Erreur lors de la recherche des téléphones pour la caserne {}.",
                    station, exception);
            throw exception;
        }
    }
}