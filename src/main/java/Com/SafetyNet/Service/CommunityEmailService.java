package Com.SafetyNet.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import Com.SafetyNet.Model.Person;
import Com.SafetyNet.Repository.PersonRepository;

/**
 * Service chargé de récupérer les adresses e-mail des habitants
 * d'une ville.
 *
 * Il recherche les personnes de la ville demandée et retourne
 * leurs adresses e-mail sans doublons.
 */
@Service
public class CommunityEmailService {

    private final PersonRepository personRepository;

    /**
     * Initialise le service avec le repository des personnes.
     *
     * @param personRepository accès aux données des personnes
     */
    public CommunityEmailService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    /**
     * Récupère les adresses e-mail des habitants d'une ville.
     *
     * @param city ville recherchée
     * @return liste des adresses e-mail sans doublons
     */
    public List<String> getEmailsParVille(String city) {

        return personRepository.findByCity(city).stream()
                .map(Person::getEmail)
                .filter(email -> email != null && !email.isBlank())
                .distinct()
                .toList();
    }
}