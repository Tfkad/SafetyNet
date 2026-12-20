package Com.SafetyNet.Service;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.List;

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
     * Récupère les personnes habitant à une adresse.
     *
     * @param address adresse recherchée
     * @return liste des personnes à cette adresse
     */
    public List<Person> getPersonnesParAdresse(String address) {

        return personRepository.findByAddress(address);
    }

    /**
     * Recherche les enfants de 18 ans ou moins habitant à une adresse.
     *
     * @param address adresse recherchée
     * @return liste des enfants trouvés
     */
    public List<Person> getEnfantsParAdresse(String address) {

        return getPersonnesParAdresse(address).stream()
                .filter(person -> {
                    MedicalRecord record = trouverDossierMedical(person);

                    return record != null
                            && calculerAge(record.getBirthdate()) <= 18;
                })
                .toList();
    }

    /**
     * Récupère les autres membres du foyer d'un enfant.
     *
     * @param enfant enfant concerné
     * @return liste des autres personnes habitant à la même adresse
     */
    public List<Person> getAutresMembresFoyer(Person enfant) {

        return getPersonnesParAdresse(enfant.getAddress()).stream()
                .filter(person ->
                        !(person.getFirstName().equals(enfant.getFirstName())
                        && person.getLastName().equals(enfant.getLastName())))
                .toList();
    }
}