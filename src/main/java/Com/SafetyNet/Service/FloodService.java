package Com.SafetyNet.Service;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.stereotype.Service;

import Com.SafetyNet.DTO.FloodAddressDTO;
import Com.SafetyNet.DTO.FloodStationDTO;
import Com.SafetyNet.Model.MedicalRecord;
import Com.SafetyNet.Model.Person;
import Com.SafetyNet.Repository.FirestationRepository;
import Com.SafetyNet.Repository.MedicalRecordRepository;
import Com.SafetyNet.Repository.PersonRepository;

/**
 * Service chargé de gérer les alertes d'inondation.
 *
 * Il récupère les habitants desservis par plusieurs casernes
 * et regroupe leurs informations par adresse.
 */
@Service
public class FloodService {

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
    public FloodService(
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
     * Récupère les habitants regroupés par adresse pour plusieurs casernes.
     *
     * @param stations numéros des casernes recherchées
     * @return liste des foyers et de leurs habitants
     */
    public List<FloodAddressDTO> getFloodStations(List<String> stations) {

        List<String> adresses = stations.stream()
                .flatMap(station ->
                        firestationRepository.findAddressesByStation(station).stream())
                .distinct()
                .toList();

        return adresses.stream()
                .map(address -> {
                    List<FloodStationDTO> habitants =
                            personRepository.findByAddress(address).stream()
                                    .map(person -> {
                                        MedicalRecord record =
                                                trouverDossierMedical(person);

                                        int age = calculerAge(record.getBirthdate());

                                        return new FloodStationDTO(
                                                person.getFirstName(),
                                                person.getLastName(),
                                                age,
                                                person.getPhone(),
                                                record.getMedications(),
                                                record.getAllergies());
                                    })
                                    .toList();

                    return new FloodAddressDTO(address, habitants);
                })
                .toList();
    }
}