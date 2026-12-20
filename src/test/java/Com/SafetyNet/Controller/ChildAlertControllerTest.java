package Com.SafetyNet.Controller;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Com.SafetyNet.DTO.ChildAlertDTO;
import Com.SafetyNet.Repository.DataLoader;
import Com.SafetyNet.Repository.PersonRepository;
import Com.SafetyNet.Repository.MedicalRecordRepository;
import Com.SafetyNet.Service.ChildAlertService;

/**
 * Tests unitaires du contrôleur ChildAlertController.
 *
 * Vérifie la récupération des enfants et des autres membres
 * du foyer à partir d'une adresse.
 */
class ChildAlertControllerTest {

    private ChildAlertController childAlertController;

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

        MedicalRecordRepository medicalRecordRepository =
                new MedicalRecordRepository(dataLoader);

        ChildAlertService childAlertService =
                new ChildAlertService(
                        personRepository,
                        medicalRecordRepository);

        childAlertController =
                new ChildAlertController(childAlertService);
    }

    /**
     * Vérifie que le contrôleur retourne les enfants
     * habitant à l'adresse indiquée.
     */
    @Test
    void testGetChildAlert() {

        List<ChildAlertDTO> enfants =
                childAlertController.getChildAlert("1509 Culver St");

        assertNotNull(enfants);
        assertFalse(enfants.isEmpty());

        for (ChildAlertDTO enfant : enfants) {
            assertNotNull(enfant.getFirstName());
            assertNotNull(enfant.getLastName());
            assertTrue(enfant.getAge() <= 18);
            assertNotNull(enfant.getOtherPersons());
        }
    }

    /**
     * Vérifie que le contrôleur retourne une liste vide
     * lorsqu'aucun enfant ne correspond à l'adresse.
     */
    @Test
    void testGetChildAlertSansEnfant() {

        List<ChildAlertDTO> enfants =
                childAlertController.getChildAlert("adresse inconnue");

        assertNotNull(enfants);
        assertTrue(enfants.isEmpty());
    }
}