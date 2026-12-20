package Com.SafetyNet.Service;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Com.SafetyNet.Repository.DataLoader;
import Com.SafetyNet.Repository.PersonRepository;
import Com.SafetyNet.Repository.FirestationRepository;

/**
 * Tests unitaires du service PhoneAlertService.
 *
 * Vérifie la récupération des numéros de téléphone
 * des habitants desservis par une caserne.
 */
class PhoneAlertServiceTest {

    private PhoneAlertService phoneAlertService;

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

        phoneAlertService = new PhoneAlertService(
                firestationRepository,
                personRepository);
    }

    /**
     * Vérifie que les numéros de téléphone sont récupérés
     * pour la caserne indiquée.
     */
    @Test
    void testGetTelephonesParCaserne() {

        List<String> telephones =
                phoneAlertService.getTelephonesParCaserne("1");

        assertNotNull(telephones);
        assertFalse(telephones.isEmpty());

        for (String telephone : telephones) {
            assertNotNull(telephone);
            assertFalse(telephone.isBlank());
        }
    }

    /**
     * Vérifie qu'une caserne inconnue ne retourne aucun numéro.
     */
    @Test
    void testGetTelephonesParCaserneInconnue() {

        List<String> telephones =
                phoneAlertService.getTelephonesParCaserne("999");

        assertNotNull(telephones);
        assertTrue(telephones.isEmpty());
    }
}