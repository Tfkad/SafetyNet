package Com.SafetyNet.Controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Collections;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import Com.SafetyNet.Repository.PersonRepository;

/**
 * Tests unitaires du contrôleur HomeController.
 */
@ExtendWith(MockitoExtension.class)
class HomeControllerTest {

    @Mock
    private PersonRepository personRepository;

    @InjectMocks
    private HomeController homeController;

    /**
     * Vérifie le message de fonctionnement du serveur.
     */
    @Test
    void test() {

        String response = homeController.test();

        assertEquals(
                "Félicitations ! Le serveur Web SafetyNet fonctionne.",
                response
        );
    }

    /**
     * Vérifie la réception d'un message POST.
     */
    @Test
    void testPost() {

        String response = homeController.testPost("Bonjour SafetyNet");

        assertEquals(
                "Message reçu par le serveur : Bonjour SafetyNet",
                response
        );
    }

    /**
     * Vérifie la récupération des paramètres nom et prénom.
     */
    @Test
    void testGet() {

        String response = homeController.testGet("Dupont", "Jean");

        assertEquals(
                "Bonjour Jean Dupont, bienvenue dans SafetyNet !",
                response
        );
    }

    /**
     * Vérifie le nombre de personnes chargées dans le repository.
     */
    @Test
    void testData() {

        when(personRepository.findAll())
                .thenReturn(Collections.emptyList());

        String response = homeController.testData();

        assertEquals(
                "Nombre de personnes chargées : 0",
                response
        );

        verify(personRepository).findAll();
    }
}