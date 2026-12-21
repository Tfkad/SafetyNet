package Com.SafetyNet.Service;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Com.SafetyNet.Repository.DataLoader;
import Com.SafetyNet.Repository.PersonRepository;

/**
 * Tests unitaires du service CommunityEmailService.
 *
 * Vérifie la récupération des adresses e-mail des habitants
 * d'une ville et l'absence de doublons.
 */
class CommunityEmailServiceTest {

    private CommunityEmailService communityEmailService;

    /**
     * Initialise le repository et le service avant chaque test.
     *
     * @throws IOException si le fichier data.json ne peut pas être chargé
     */
    @BeforeEach
    void setUp() throws IOException {
        DataLoader dataLoader = new DataLoader();

        PersonRepository personRepository =
                new PersonRepository(dataLoader);

        communityEmailService =
                new CommunityEmailService(personRepository);
    }

    /**
     * Vérifie la récupération des e-mails d'une ville existante.
     */
    @Test
    void testGetEmailsParVille() {
        List<String> emails =
                communityEmailService.getEmailsParVille("Culver");

        assertNotNull(emails);
        assertFalse(emails.isEmpty());
        assertTrue(emails.stream().allMatch(
                email -> email != null && !email.isBlank()));
    }

    /**
     * Vérifie que les adresses e-mail retournées sont sans doublons.
     */
    @Test
    void testEmailsSansDoublons() {
        List<String> emails =
                communityEmailService.getEmailsParVille("Culver");

        assertEquals(
                emails.size(),
                emails.stream().distinct().count());
    }

    /**
     * Vérifie le résultat pour une ville inexistante.
     */
    @Test
    void testVilleInexistante() {
        List<String> emails =
                communityEmailService.getEmailsParVille("VilleInconnue");

        assertNotNull(emails);
        assertTrue(emails.isEmpty());
    }
}