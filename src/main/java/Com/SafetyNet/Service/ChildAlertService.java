package Com.SafetyNet.Service;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import Com.SafetyNet.Model.Person;
import Com.SafetyNet.Model.MedicalRecord;
import Com.SafetyNet.Repository.PersonRepository;
import Com.SafetyNet.Repository.MedicalRecordRepository;

/**
 * Service chargé de gérer les traitements liés à l'alerte enfant.
 *
 * Il recherche les personnes habitant à une adresse,
 * identifie les enfants et récupère les autres membres du foyer.
 */
@Service
public class ChildAlertService {

    private static final Logger logger =
            LoggerFactory.getLogger(ChildAlertService.class);

    private final PersonRepository personRepository;
    private final MedicalRecordRepository medicalRecordRepository;

    /**
     * Constructeur du service.
     *
     * @param personRepository accès aux données des personnes
     * @param medicalRecordRepository accès aux dossiers médicaux
     */
    public ChildAlertService(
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
     * Récupère les personnes habitant à une adresse.
     *
     * @param address adresse recherchée
     * @return liste des personnes à cette adresse
     */
    public List<Person> getPersonnesParAdresse(String address) {

        logger.debug("Recherche des habitants à l'adresse {}.", address);

        List<Person> persons = personRepository.findByAddress(address);

        logger.debug("{} personne(s) trouvée(s) à cette adresse.",
                persons.size());

        return persons;
    }

    /**
     * Recherche les enfants de 18 ans ou moins habitant à une adresse.
     *
     * @param address adresse recherchée
     * @return liste des enfants trouvés
     */
    public List<Person> getEnfantsParAdresse(String address) {

        logger.info("Recherche des enfants à l'adresse {}.", address);

        List<Person> children = getPersonnesParAdresse(address).stream()
                .filter(person -> {
                    MedicalRecord record = trouverDossierMedical(person);

                    return record != null
                            && calculerAge(record.getBirthdate()) <= 18;
                })
                .toList();

        logger.debug("{} enfant(s) trouvé(s) à cette adresse.",
                children.size());

        return children;
    }

    /**
     * Récupère les autres membres du foyer d'un enfant.
     *
     * @param enfant enfant concerné
     * @return liste des autres personnes habitant à la même adresse
     */
    public List<Person> getAutresMembresFoyer(Person enfant) {

        logger.debug("Recherche des autres membres du foyer.");

        List<Person> householdMembers =
                getPersonnesParAdresse(enfant.getAddress()).stream()
                        .filter(person ->
                                !(person.getFirstName().equals(enfant.getFirstName())
                                && person.getLastName().equals(enfant.getLastName())))
                        .toList();

        logger.debug("{} autre(s) membre(s) trouvé(s) dans le foyer.",
                householdMembers.size());

        return householdMembers;
    }
}