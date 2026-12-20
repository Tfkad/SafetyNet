package Com.SafetyNet.Service;

import java.time.LocalDate;
import java.time.Period;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import Com.SafetyNet.Repository.DataLoader;
import Com.SafetyNet.Service.FirestationService;

public class FirestationServiceTest {

	@Test
	void testGetPersonnesParCaserne() throws Exception {
	    DataLoader dataLoader = new DataLoader();
	    FirestationService service = new FirestationService(dataLoader);

	    var personnes = service.getPersonnesParCaserne("1");

	    assertNotNull(personnes);
	    assertFalse(personnes.isEmpty());
	}
	
	@Test
	void testCalculerAge() throws Exception {
	    DataLoader dataLoader = new DataLoader();
	    FirestationService service = new FirestationService(dataLoader);

	    int age = service.calculerAge("01/01/2000");

	    int ageAttendu = Period.between(
	            LocalDate.of(2000, 1, 1),
	            LocalDate.now()
	    ).getYears();

	    assertEquals(ageAttendu, age);
	}
	
	@Test
	void testCompterEnfants() throws Exception {
	    DataLoader dataLoader = new DataLoader();
	    FirestationService service = new FirestationService(dataLoader);

	    var personnes = service.getPersonnesParCaserne("1");

	    int nombreEnfants = service.compterEnfants(personnes);

	    assertTrue(nombreEnfants >= 0);
	}
	
	@Test
	void testCompterAdultes() throws Exception {
	    DataLoader dataLoader = new DataLoader();
	    FirestationService service = new FirestationService(dataLoader);

	    var personnes = service.getPersonnesParCaserne("1");

	    int nombreAdultes = service.compterAdultes(personnes);

	    assertTrue(nombreAdultes >= 0);
	}
	
	@Test
	void testGetFirestationResponse() throws Exception {
	    DataLoader dataLoader = new DataLoader();
	    FirestationService service = new FirestationService(dataLoader);

	    var response = service.getFirestationResponse("1");

	    assertNotNull(response);
	    assertNotNull(response.getPersons());
	    assertTrue(response.getAdultCount() >= 0);
	    assertTrue(response.getChildCount() >= 0);
	}
	
}
