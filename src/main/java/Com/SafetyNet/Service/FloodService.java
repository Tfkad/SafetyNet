package Com.SafetyNet.Service;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

    private static final Logger logger =
            LoggerFactory.getLogger(FloodService.class);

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
     * Récupère les habitants regroupés par adresse pour plusieurs casernes.
     *
     * @param stations numéros des casernes recherchées
     * @return liste des foyers et de leurs habitants
     */
    public List<FloodAddressDTO> getFloodStations(List<String> stations) {

        logger.info("Début de la recherche des foyers pour les casernes {}.",
                stations);

        try {
            List<String> adresses = stations.stream()
                    .flatMap(station ->
                            firestationRepository.findAddressesByStation(station).stream())
                    .distinct()
                    .toList();

            logger.debug("{} adresse(s) distincte(s) trouvée(s).",
                    adresses.size());

            List<FloodAddressDTO> result = adresses.stream()
                    .map(address -> {
                        List<FloodStationDTO> habitants =
                                personRepository.findByAddress(address).stream()
                                        .map(person -> {
                                            MedicalRecord record =
                                                    trouverDossierMedical(person);

                                            if (record == null) {
                                                logger.error(
                                                        "Dossier médical introuvable pour un habitant de l'adresse {}.",
                                                        address);
                                                return null;
                                            }

                                            int age = calculerAge(record.getBirthdate());

                                            return new FloodStationDTO(
                                                    person.getFirstName(),
                                                    person.getLastName(),
                                                    age,
                                                    person.getPhone(),
                                                    record.getMedications(),
                                                    record.getAllergies());
                                        })
                                        .filter(habitant -> habitant != null)
                                        .toList();

                        logger.debug("{} habitant(s) trouvé(s) à l'adresse {}.",
                                habitants.size(), address);

                        return new FloodAddressDTO(address, habitants);
                    })
                    .toList();

            logger.info("Recherche des foyers terminée : {} adresse(s) traitée(s).",
                    result.size());

            return result;

        } catch (Exception exception) {
            logger.error("Erreur lors de la recherche des foyers pour les casernes {}.",
                    stations, exception);
            throw exception;
        }
    }
}