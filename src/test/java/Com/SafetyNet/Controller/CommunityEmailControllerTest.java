package Com.SafetyNet.Controller;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Com.SafetyNet.Repository.DataLoader;
import Com.SafetyNet.Repository.PersonRepository;
import Com.SafetyNet.Service.CommunityEmailService;

/**
 * Tests unitaires du contrôleur CommunityEmailController.
 *
 * Vérifie la récupération des adresses e-mail des habitants
 * d'une ville.
 */
class CommunityEmailControllerTest {

    private CommunityEmailController communityEmailController;

    /**
     * Initialise le repository, le service et le contrôleur
     * avant chaque test.
     *
     * @throws IOException si le fichier data.json ne peut pas être chargé
     */
    @BeforeEach
    void setUp() throws IOException {
        DataLoader dataLoader = new DataLoader();

        PersonRepository personRepository =
                new PersonRepository(dataLoader);

        CommunityEmailService communityEmailService =
                new CommunityEmailService(personRepository);

        communityEmailController =
                new CommunityEmailController(communityEmailService);
    }

    /**
     * Vérifie la récupération des e-mails d'une ville existante.
     */
    @Test
    void testGetCommunityEmail() {
        List<String> response =
                communityEmailController.getCommunityEmail("Culver");

        assertNotNull(response);
        assertFalse(response.isEmpty());
        assertTrue(response.stream().allMatch(
                email -> email != null && !email.isBlank()));
    }

    /**
     * Vérifie le résultat pour une ville inexistante.
     */
    @Test
    void testVilleInexistante() {
        List<String> response =
                communityEmailController.getCommunityEmail("VilleInconnue");

        assertNotNull(response);
        assertTrue(response.isEmpty());
    }
}