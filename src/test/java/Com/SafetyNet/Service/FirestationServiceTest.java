package Com.SafetyNet.Service;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Com.SafetyNet.Model.Person;
import Com.SafetyNet.Repository.DataLoader;
import Com.SafetyNet.Repository.PersonRepository;
import Com.SafetyNet.Repository.FirestationRepository;
import Com.SafetyNet.Repository.MedicalRecordRepository;

/**
 * Tests unitaires du service FirestationService.
 *
 * Vérifie la récupération des personnes par caserne,
 * le calcul des âges et le décompte des adultes et enfants.
 */
class FirestationServiceTest {

    private FirestationService firestationService;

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

        FirestationRepository firestationRepository =
                new FirestationRepository(dataLoader);

        MedicalRecordRepository medicalRecordRepository =
                new MedicalRecordRepository(dataLoader);

        firestationService = new FirestationService(
                personRepository,
                firestationRepository,
                medicalRecordRepository);
    }

    /**
     * Vérifie la récupération des personnes couvertes par une caserne.
     */
    @Test
    void testGetPersonnesParCaserne() {
        List<Person> persons =
                firestationService.getPersonnesParCaserne("1");

        assertNotNull(persons);
        assertFalse(persons.isEmpty());
    }

    /**
     * Vérifie le calcul de l'âge d'une personne.
     */
    @Test
    void testCalculerAge() {
        int age = firestationService.calculerAge("01/01/2000");

        assertTrue(age >= 25);
    }

    /**
     * Vérifie le décompte des enfants.
     */
    @Test
    void testCompterEnfants() {
        List<Person> persons =
                firestationService.getPersonnesParCaserne("1");

        int childCount =
                firestationService.compterEnfants(persons);

        assertTrue(childCount >= 0);
    }

    /**
     * Vérifie le décompte des adultes.
     */
    @Test
    void testCompterAdultes() {
        List<Person> persons =
                firestationService.getPersonnesParCaserne("1");

        int adultCount =
                firestationService.compterAdultes(persons);

        assertTrue(adultCount >= 0);
    }

    /**
     * Vérifie la création de la réponse complète pour une caserne.
     */
    @Test
    void testGetFirestationResponse() {
        var response =
                firestationService.getFirestationResponse("1");

        assertNotNull(response);
        assertNotNull(response.getPersons());
        assertTrue(response.getAdultCount() >= 0);
        assertTrue(response.getChildCount() >= 0);
    }
}
