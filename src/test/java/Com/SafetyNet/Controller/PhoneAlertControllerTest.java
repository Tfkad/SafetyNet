package Com.SafetyNet.Controller;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Com.SafetyNet.Repository.DataLoader;
import Com.SafetyNet.Repository.PersonRepository;
import Com.SafetyNet.Repository.FirestationRepository;
import Com.SafetyNet.Service.PhoneAlertService;

/**
 * Tests unitaires du contrôleur PhoneAlertController.
 *
 * Vérifie la récupération des numéros de téléphone
 * des habitants desservis par une caserne.
 */
class PhoneAlertControllerTest {

    private PhoneAlertController phoneAlertController;

    /**
     * Initialise les repositories, le service et le contrôleur
     * avant chaque test.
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

        PhoneAlertService phoneAlertService =
                new PhoneAlertService(
                        firestationRepository,
                        personRepository);

        phoneAlertController =
                new PhoneAlertController(phoneAlertService);
    }

    /**
     * Vérifie que le contrôleur retourne les numéros
     * de téléphone pour une caserne existante.
     */
    @Test
    void testGetPhoneAlert() {

        List<String> telephones =
                phoneAlertController.getPhoneAlert("1");

        assertNotNull(telephones);
        assertFalse(telephones.isEmpty());

        for (String telephone : telephones) {
            assertNotNull(telephone);
            assertFalse(telephone.isBlank());
        }
    }

    /**
     * Vérifie qu'une caserne inconnue retourne
     * une liste vide.
     */
    @Test
    void testGetPhoneAlertCaserneInconnue() {

        List<String> telephones =
                phoneAlertController.getPhoneAlert("999");

        assertNotNull(telephones);
        assertTrue(telephones.isEmpty());
    }
}