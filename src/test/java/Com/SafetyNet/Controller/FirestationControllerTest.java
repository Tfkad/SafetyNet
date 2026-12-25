package Com.SafetyNet.Controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Collections;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import Com.SafetyNet.DTO.FirestationResponseDTO;
import Com.SafetyNet.Service.FirestationService;

/**
 * Tests unitaires du contrôleur FirestationController.
 *
 * Le service est simulé avec Mockito afin de tester
 * uniquement le comportement du contrôleur.
 */
@ExtendWith(MockitoExtension.class)
class FirestationControllerTest {

    @Mock
    private FirestationService firestationService;

    @InjectMocks
    private FirestationController firestationController;

    /**
     * Vérifie que le contrôleur retourne correctement
     * la réponse fournie par le service.
     */
    @Test
    void testGetFirestation() {

        // Arrange : préparation de la réponse attendue.
        FirestationResponseDTO expectedResponse =
                new FirestationResponseDTO(
                        Collections.emptyList(),
                        3,
                        2
                );

        when(firestationService.getFirestationResponse("1"))
                .thenReturn(expectedResponse);

        // Act : appel de la méthode du contrôleur.
        FirestationResponseDTO response =
                firestationController.getFirestation("1");

        // Assert : vérification du résultat.
        assertNotNull(response);
        assertSame(expectedResponse, response);
        assertEquals(3, response.getAdultCount());
        assertEquals(2, response.getChildCount());
        assertEquals(0, response.getPersons().size());

        // Vérification de l'appel au service.
        verify(firestationService).getFirestationResponse("1");
    }

    /**
     * Vérifie que le contrôleur propage une exception
     * lorsque le service rencontre une erreur.
     */
    @Test
    void testGetFirestationWhenServiceThrowsException() {

        // Arrange : simulation d'une erreur du service.
        when(firestationService.getFirestationResponse("99"))
                .thenThrow(new RuntimeException("Erreur de test"));

        // Act et Assert : vérification de la propagation.
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> firestationController.getFirestation("99")
        );

        assertEquals("Erreur de test", exception.getMessage());

        // Vérification de l'appel au service.
        verify(firestationService).getFirestationResponse("99");
    }
}