package Com.SafetyNet.Service;

import java.util.List;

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

        List<String> adresses =
                firestationRepository.findAddressesByStation(station);

        return adresses.stream()
                .flatMap(address ->
                        personRepository.findByAddress(address).stream())
                .map(Person::getPhone)
                .filter(phone -> phone != null && !phone.isBlank())
                .distinct()
                .toList();
    }
}