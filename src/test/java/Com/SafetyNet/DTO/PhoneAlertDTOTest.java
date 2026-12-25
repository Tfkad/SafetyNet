package Com.SafetyNet.DTO;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

/**
 * Tests unitaires de la classe PhoneAlertDTO.
 */
class PhoneAlertDTOTest {

    /**
     * Vérifie que le constructeur initialise correctement
     * le numéro de téléphone.
     */
    @Test
    void testConstructor() {

        // Création du DTO
        PhoneAlertDTO dto = new PhoneAlertDTO("0612345678");

        // Vérification de la création
        assertNotNull(dto);

        // Vérification de la valeur du téléphone
        assertEquals("0612345678", dto.getPhone());
    }

    /**
     * Vérifie que le getter retourne le bon numéro.
     */
    @Test
    void testGetPhone() {

        // Création du DTO
        PhoneAlertDTO dto = new PhoneAlertDTO("0678901234");

        // Vérification du getter
        assertEquals("0678901234", dto.getPhone());
    }
}