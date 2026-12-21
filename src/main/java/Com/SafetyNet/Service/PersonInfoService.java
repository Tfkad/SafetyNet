package Com.SafetyNet.Service;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import Com.SafetyNet.DTO.PersonInfoDTO;
import Com.SafetyNet.Model.MedicalRecord;
import Com.SafetyNet.Model.Person;
import Com.SafetyNet.Repository.MedicalRecordRepository;
import Com.SafetyNet.Repository.PersonRepository;

/**
 * Service chargé de gérer les informations personnelles et médicales.
 *
 * Il recherche les personnes par leur nom de famille, récupère leurs
 * dossiers médicaux et construit les DTO nécessaires à l'endpoint /personInfo.
 */
@Service
public class PersonInfoService {

    private static final Logger logger =
            LoggerFactory.getLogger(PersonInfoService.class);

    private final PersonRepository personRepository;
    private final MedicalRecordRepository medicalRecordRepository;

    /**
     * Initialise le service avec les repositories nécessaires.
     *
     * @param personRepository accès aux données des personnes
     * @param medicalRecordRepository accès aux dossiers médicaux
     */
    public PersonInfoService(
            PersonRepository personRepository,
            MedicalRecordRepository medicalRecordRepository) {
        this.personRepository = personRepository;
        this.medicalRecordRepository = medicalRecordRepository;
    }

    /**
     * Calcule l'âge d'une personne à partir de sa date de naissance.
     *
     * @param birthdate date de naissance au format MM/dd/yyyy
     * @return âge de la personne
     */
    public int calculerAge(String birthdate) {
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("MM/dd/yyyy");

        LocalDate dateNaissance = LocalDate.parse(birthdate, formatter);
        int age = Period.between(dateNaissance, LocalDate.now()).getYears();

        logger.debug("Âge calculé : {} ans", age);

        return age;
    }

    /**
     * Recherche toutes les personnes portant le nom indiqué
     * et récupère leurs informations personnelles et médicales.
     *
     * @param lastName nom de famille recherché
     * @return liste des DTO contenant les informations des personnes
     */
    public List<PersonInfoDTO> getPersonInfo(String lastName) {

        logger.info("Recherche des informations pour le nom : {}", lastName);

        try {
            List<Person> personnes =
                    personRepository.findByLastName(lastName);

            logger.debug("{} personne(s) trouvée(s) pour le nom {}",
                    personnes.size(), lastName);

            List<PersonInfoDTO> result = personnes.stream()
                    .map(person -> {
                        MedicalRecord record =
                                medicalRecordRepository.findByFirstNameAndLastName(
                                        person.getFirstName(),
                                        person.getLastName());

                        if (record == null) {
                            logger.debug(
                                    "Aucun dossier médical trouvé pour {} {}",
                                    person.getFirstName(),
                                    person.getLastName());
                            return null;
                        }

                        int age = calculerAge(record.getBirthdate());

                        return new PersonInfoDTO(
                                person.getFirstName(),
                                person.getLastName(),
                                person.getAddress(),
                                age,
                                person.getEmail(),
                                record.getMedications().toArray(new String[0]),
                                record.getAllergies().toArray(new String[0]));
                    })
                    .filter(personInfo -> personInfo != null)
                    .toList();

            logger.info("{} résultat(s) retourné(s) pour le nom {}",
                    result.size(), lastName);

            return result;

        } catch (RuntimeException e) {
            logger.error(
                    "Erreur lors de la recherche des informations pour le nom {}",
                    lastName, e);
            throw e;
        }
    }
}