package Com.SafetyNet.Service;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.List;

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
        return firestationRepository.findAddressesByStation(stationNumber);
    }

    /**
     * Récupère les personnes habitant aux adresses desservies
     * par une caserne.
     *
     * @param stationNumber numéro de la caserne
     * @return liste des personnes concernées
     */
    public List<Person> getPersonnesParCaserne(String stationNumber) {

        List<String> addresses = getAdressesParCaserne(stationNumber);

        return addresses.stream()
                .flatMap(address ->
                        personRepository.findByAddress(address).stream())
                .toList();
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

        LocalDate dateNaissance =
                LocalDate.parse(birthdate, formatter);

        return Period.between(dateNaissance, LocalDate.now()).getYears();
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

        List<Person> persons = getPersonnesParCaserne(stationNumber);

        List<FirestationPersonDTO> personsDTO = persons.stream()
                .map(this::convertirEnDTO)
                .toList();

        int adultCount = compterAdultes(persons);
        int childCount = compterEnfants(persons);

        return new FirestationResponseDTO(
                personsDTO,
                adultCount,
                childCount);
    }
}