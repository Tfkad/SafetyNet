package Com.SafetyNet.Service;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import Com.SafetyNet.DTO.FirestationPersonDTO;
import Com.SafetyNet.DTO.FirestationResponseDTO;
import Com.SafetyNet.Model.MedicalRecord;
import Com.SafetyNet.Model.Person;
import Com.SafetyNet.Repository.FirestationRepository;
import Com.SafetyNet.Repository.MedicalRecordRepository;
import Com.SafetyNet.Repository.PersonRepository;

/**
 * Service chargé de gérer les traitements liés à une caserne.
 *
 * Il récupère les données auprès des repositories,
 * effectue les calculs nécessaires et prépare la réponse DTO.
 */
@Service
public class FirestationService {

    private static final Logger logger =
            LoggerFactory.getLogger(FirestationService.class);

    private final PersonRepository personRepository;
    private final FirestationRepository firestationRepository;
    private final MedicalRecordRepository medicalRecordRepository;

    /**
     * Constructeur du service.
     *
     * @param personRepository accès aux données des personnes
     * @param firestationRepository accès aux données des casernes
     * @param medicalRecordRepository accès aux dossiers médicaux
     */
    public FirestationService(
            PersonRepository personRepository,
            FirestationRepository firestationRepository,
            MedicalRecordRepository medicalRecordRepository) {

        this.personRepository = personRepository;
        this.firestationRepository = firestationRepository;
        this.medicalRecordRepository = medicalRecordRepository;
    }

    /**
     * Récupère les adresses desservies par une caserne.
     *
     * @param stationNumber numéro de la caserne
     * @return liste des adresses correspondantes
     */
    public List<String> getAdressesParCaserne(String stationNumber) {

        logger.debug("Recherche des adresses de la caserne {}.", stationNumber);

        List<String> addresses =
                firestationRepository.findAddressesByStation(stationNumber);

        logger.debug("{} adresse(s) trouvée(s).", addresses.size());

        return addresses;
    }

    /**
     * Récupère les personnes habitant aux adresses desservies
     * par une caserne.
     *
     * @param stationNumber numéro de la caserne
     * @return liste des personnes concernées
     */
    public List<Person> getPersonnesParCaserne(String stationNumber) {

        logger.debug("Recherche des habitants de la caserne {}.", stationNumber);

        List<String> addresses = getAdressesParCaserne(stationNumber);

        List<Person> persons = addresses.stream()
                .flatMap(address ->
                        personRepository.findByAddress(address).stream())
                .toList();

        logger.debug("{} personne(s) trouvée(s).", persons.size());

        return persons;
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
                person.getFirstName(),
                person.getLastName());
    }

    /**
     * Compte les enfants de 18 ans ou moins dans une liste.
     *
     * @param persons liste des personnes
     * @return nombre d'enfants
     */
    public int compterEnfants(List<Person> persons) {

        int count = 0;

        for (Person person : persons) {
            MedicalRecord record = trouverDossierMedical(person);

            if (record != null && calculerAge(record.getBirthdate()) <= 18) {
                count++;
            }
        }

        logger.debug("{} enfant(s) trouvé(s).", count);

        return count;
    }

    /**
     * Compte les adultes de plus de 18 ans dans une liste.
     *
     * @param persons liste des personnes
     * @return nombre d'adultes
     */
    public int compterAdultes(List<Person> persons) {

        int count = 0;

        for (Person person : persons) {
            MedicalRecord record = trouverDossierMedical(person);

            if (record != null && calculerAge(record.getBirthdate()) > 18) {
                count++;
            }
        }

        logger.debug("{} adulte(s) trouvé(s).", count);

        return count;
    }

    /**
     * Convertit une personne en DTO adapté à la réponse Firestation.
     *
     * @param person personne à convertir
     * @return DTO contenant les informations utiles
     */
    public FirestationPersonDTO convertirEnDTO(Person person) {

        return new FirestationPersonDTO(
                person.getFirstName(),
                person.getLastName(),
                person.getAddress(),
                person.getPhone());
    }

    /**
     * Prépare la réponse complète pour une caserne.
     *
     * @param stationNumber numéro de la caserne
     * @return réponse contenant les personnes, les adultes et les enfants
     */
    public FirestationResponseDTO getFirestationResponse(String stationNumber) {

        logger.info("Début du traitement de la demande pour la caserne {}.",
                stationNumber);

        try {
            List<Person> persons = getPersonnesParCaserne(stationNumber);

            List<FirestationPersonDTO> personsDTO = persons.stream()
                    .map(this::convertirEnDTO)
                    .toList();

            int adultCount = compterAdultes(persons);
            int childCount = compterEnfants(persons);

            FirestationResponseDTO response = new FirestationResponseDTO(
                    personsDTO,
                    adultCount,
                    childCount);

            logger.info("Demande traitée avec succès pour la caserne {}.",
                    stationNumber);

            logger.debug("Résultat : {} personne(s), {} adulte(s), {} enfant(s).",
                    personsDTO.size(), adultCount, childCount);

            return response;

        } catch (Exception exception) {
            logger.error("Erreur lors du traitement de la caserne {}.",
                    stationNumber, exception);
            throw exception;
        }
    }
}