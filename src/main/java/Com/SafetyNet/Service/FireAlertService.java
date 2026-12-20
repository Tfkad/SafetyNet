package Com.SafetyNet.Service;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.List;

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
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("MM/dd/yyyy");

        LocalDate dateNaissance = LocalDate.parse(birthdate, formatter);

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
                person.getFirstName(), person.getLastName());
    }

    /**
     * Construit les informations d'alerte incendie pour une adresse.
     *
     * @param address adresse concernée par l'incendie
     * @return réponse contenant le numéro de caserne et les habitants
     */
    public FireAlertDTO getFireAlert(String address) {

        List<Person> personnes = personRepository.findByAddress(address);

        List<FirePersonDTO> habitants = personnes.stream()
                .map(person -> {
                    MedicalRecord record = trouverDossierMedical(person);

                    int age = calculerAge(record.getBirthdate());

                    return new FirePersonDTO(
                            person.getFirstName(),
                            person.getLastName(),
                            person.getPhone(),
                            age,
                            record.getMedications(),
                            record.getAllergies());
                })
                .toList();

        List<String> stations =
                firestationRepository.findAll().stream()
                        .filter(firestation ->
                                firestation.getAddress().equals(address))
                        .map(firestation -> firestation.getStation())
                        .toList();

        String stationNumber = stations.isEmpty() ? null : stations.get(0);

        return new FireAlertDTO(stationNumber, habitants);
    }
}
