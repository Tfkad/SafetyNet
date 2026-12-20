package Com.SafetyNet.Service;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Com.SafetyNet.Model.Person;
import Com.SafetyNet.Repository.DataLoader;
import Com.SafetyNet.Repository.PersonRepository;
import Com.SafetyNet.Repository.MedicalRecordRepository;

/**
 * Tests unitaires du service ChildAlertService.
 *
 * Vérifie le calcul de l'âge, la recherche des enfants
 * et la récupération des autres membres du foyer.
 */
class ChildAlertServiceTest {

    private ChildAlertService childAlertService;

    /**
     * Initialise les repositories et le service avant chaque test.
     *
     * @throws IOException si le fichier data.json ne peut pas être chargé
     */
    @BeforeEach
    void setUp() throws IOException {
        DataLoader dataLoader = new DataLoader();

        PersonRepository personRepository =
                new PersonRepository(dataLoader);

        MedicalRecordRepository medicalRecordRepository =
                new MedicalRecordRepository(dataLoader);

        childAlertService = new ChildAlertService(
                personRepository,
                medicalRecordRepository);
    }

    /**
     * Vérifie le calcul de l'âge d'une personne.
     */
    @Test
    void testCalculerAge() {
        int age = childAlertService.calculerAge("01/01/2000");

        assertTrue(age >= 25);
    }

    /**
     * Vérifie que le service récupère les personnes d'une adresse.
     */
    @Test
    void testGetPersonnesParAdresse() {
        List<Person> personnes =
                childAlertService.getPersonnesParAdresse(
                        "1509 Culver St");

        assertFalse(personnes.isEmpty());
    }

    /**
     * Vérifie que le service identifie les enfants d'une adresse.
     */
    @Test
    void testGetEnfantsParAdresse() {
        List<Person> enfants =
                childAlertService.getEnfantsParAdresse(
                        "1509 Culver St");

        assertFalse(enfants.isEmpty());

        for (Person enfant : enfants) {
            assertTrue(
                    childAlertService.calculerAge(
                            childAlertService.trouverDossierMedical(enfant)
                                    .getBirthdate()) <= 18);
        }
    }

    /**
     * Vérifie que les autres membres du foyer sont récupérés.
     */
    @Test
    void testGetAutresMembresFoyer() {
        List<Person> enfants =
                childAlertService.getEnfantsParAdresse(
                        "1509 Culver St");

        assertFalse(enfants.isEmpty());

        Person enfant = enfants.get(0);

        List<Person> autresMembres =
                childAlertService.getAutresMembresFoyer(enfant);

        assertFalse(autresMembres.isEmpty());

        for (Person personne : autresMembres) {
            assertNotEquals(
                    enfant.getFirstName(),
                    personne.getFirstName());
        }
    }
}
