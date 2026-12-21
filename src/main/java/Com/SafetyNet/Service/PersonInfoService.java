package Com.SafetyNet.Service;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.stereotype.Service;

import Com.SafetyNet.DTO.PersonInfoDTO;
import Com.SafetyNet.Model.MedicalRecord;
import Com.SafetyNet.Model.Person;
import Com.SafetyNet.Repository.MedicalRecordRepository;
import Com.SafetyNet.Repository.PersonRepository;

/**
 * Service chargé de gérer les informations personnelles et médicales.
 *
 * Il recherche une personne, récupère son dossier médical
 * et construit les informations nécessaires à l'endpoint /personInfo.
 */
@Service
public class PersonInfoService {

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

        return Period.between(dateNaissance, LocalDate.now()).getYears();
    }

    /**
     * Recherche les informations d'une personne par son prénom et son nom.
     *
     * @param firstName prénom recherché
     * @param lastName nom recherché
     * @return DTO contenant les informations personnelles et médicales,
     *         ou null si la personne n'existe pas
     */
    public PersonInfoDTO getPersonInfo(String firstName, String lastName) {

        Person person = personRepository.findByFirstNameAndLastName(
                firstName, lastName);

        if (person == null) {
            return null;
        }

        MedicalRecord record =
                medicalRecordRepository.findByFirstNameAndLastName(
                        firstName, lastName);

        if (record == null) {
            return null;
        }

        int age = calculerAge(record.getBirthdate());

        List<String> medications = record.getMedications();
        List<String> allergies = record.getAllergies();

        return new PersonInfoDTO(
                person.getFirstName(),
                person.getLastName(),
                person.getAddress(),
                age,
                person.getEmail(),
                medications.toArray(new String[0]),
                allergies.toArray(new String[0]));
    }
}