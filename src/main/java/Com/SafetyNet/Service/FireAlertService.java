package Com.SafetyNet.Service;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import Com.SafetyNet.DTO.FireAlertDTO;
import Com.SafetyNet.DTO.FirePersonDTO;
import Com.SafetyNet.Model.MedicalRecord;
import Com.SafetyNet.Model.Person;
import Com.SafetyNet.Repository.FirestationRepository;
import Com.SafetyNet.Repository.MedicalRecordRepository;
import Com.SafetyNet.Repository.PersonRepository;

/**
 * Service chargé de gérer les alertes incendie.
 *
 * Il récupère les habitants d'une adresse, leurs informations
 * médicales et le numéro de la caserne qui dessert cette adresse.
 */
@Service
public class FireAlertService {

    private static final Logger logger =
            LoggerFactory.getLogger(FireAlertService.class);

    private final PersonRepository personRepository;
    private final MedicalRecordRepository medicalRecordRepository;
    private final FirestationRepository firestationRepository;

    /**
     * Initialise le service avec les repositories nécessaires.
     *
     * @param personRepository accès aux données des personnes
     * @param medicalRecordRepository accès aux dossiers médicaux
     * @param firestationRepository accès aux correspondances des casernes
     */
    public FireAlertService(
            PersonRepository personRepository,
            MedicalRecordRepository medicalRecordRepository,
            FirestationRepository firestationRepository) {

        this.personRepository = personRepository;
        this.medicalRecordRepository = medicalRecordRepository;
        this.firestationRepository = firestationRepository;
    }

    /**
     * Calcule l'âge d'une personne à partir de sa date de naissance.
     *
     * @param birthdate date de naissance au format MM/dd/yyyy
     * @return âge de la personne
     */
    public int calculerAge(String birthdate) {

        try {
            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("MM/dd/yyyy");

            LocalDate dateNaissance =
                    LocalDate.parse(birthdate, formatter);

            int age = Period.between(
                    dateNaissance,
                    LocalDate.now()).getYears();

            logger.debug("Âge calculé avec succès.");

            return age;

        } catch (Exception exception) {
            logger.error("Erreur lors du calcul de l'âge.", exception);
            throw exception;
        }
    }

    /**
     * Recherche le dossier médical d'une personne.
     *
     * @param person personne concernée
     * @return dossier médical trouvé ou null
     */
    public MedicalRecord trouverDossierMedical(Person person) {

        return medicalRecordRepository.findByFirstNameAndLastName(
                person.getFirstName(), person.getLastName());
    }

    /**
     * Construit les informations d'alerte incendie pour une adresse.
     *
     * @param address adresse concernée par l'incendie
     * @return réponse contenant le numéro de caserne et les habitants
     */
    public FireAlertDTO getFireAlert(String address) {

        logger.info("Début de la recherche d'alerte incendie pour l'adresse {}.",
                address);

        try {
            List<Person> personnes = personRepository.findByAddress(address);

            logger.debug("{} habitant(s) trouvé(s) à l'adresse {}.",
                    personnes.size(), address);

            List<FirePersonDTO> habitants = personnes.stream()
                    .map(person -> {
                        MedicalRecord record = trouverDossierMedical(person);

                        if (record == null) {
                            logger.error(
                                    "Dossier médical introuvable pour une personne de l'adresse {}.",
                                    address);
                            return null;
                        }

                        int age = calculerAge(record.getBirthdate());

                        return new FirePersonDTO(
                                person.getFirstName(),
                                person.getLastName(),
                                person.getPhone(),
                                age,
                                record.getMedications(),
                                record.getAllergies());
                    })
                    .filter(habitant -> habitant != null)
                    .toList();

            List<String> stations = firestationRepository.findAll().stream()
                    .filter(firestation ->
                            firestation.getAddress().equals(address))
                    .map(firestation -> firestation.getStation())
                    .toList();

            String stationNumber =
                    stations.isEmpty() ? null : stations.get(0);

            if (stationNumber == null) {
                logger.debug("Aucune caserne associée à l'adresse {}.",
                        address);
            }

            FireAlertDTO response =
                    new FireAlertDTO(stationNumber, habitants);

            logger.info("Alerte incendie préparée pour l'adresse {}.",
                    address);

            logger.debug("{} habitant(s) avec dossier médical disponible.",
                    habitants.size());

            return response;

        } catch (Exception exception) {
            logger.error(
                    "Erreur lors de la préparation de l'alerte incendie pour l'adresse {}.",
                    address, exception);
            throw exception;
        }
    }
}