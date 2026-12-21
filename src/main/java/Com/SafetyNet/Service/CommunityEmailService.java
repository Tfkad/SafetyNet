package Com.SafetyNet.Service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

    private static final Logger logger =
            LoggerFactory.getLogger(CommunityEmailService.class);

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

        logger.info("Recherche des adresses e-mail pour la ville : {}", city);

        try {
            List<String> emails = personRepository.findByCity(city).stream()
                    .map(Person::getEmail)
                    .filter(email -> email != null && !email.isBlank())
                    .distinct()
                    .toList();

            logger.debug("Nombre d'adresses e-mail trouvées pour {} : {}",
                    city, emails.size());

            logger.info("Recherche des adresses e-mail terminée pour la ville : {}",
                    city);

            return emails;

        } catch (Exception e) {
            logger.error("Erreur lors de la recherche des e-mails pour la ville : {}",
                    city, e);
            throw e;
        }
    }
}