package Com.SafetyNet.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import Com.SafetyNet.Service.FirestationService;
import Com.SafetyNet.DTO.FirestationResponse;

@RestController
public class FirestationController {

	private static final Logger logger =
	        LoggerFactory.getLogger(FirestationController.class);
	
	private final FirestationService firestationService;

	public FirestationController(FirestationService firestationService) {
	    this.firestationService = firestationService;
	}
	
	@GetMapping("/firestation")
	public FirestationResponse getFirestation(
	        @RequestParam String stationNumber) {

		logger.info("Requête reçue : GET /firestation?stationNumber={}", stationNumber);
		
		FirestationResponse response =
		        firestationService.getFirestationResponse(stationNumber);

		logger.info("Réponse envoyée : {} adultes et {} enfants",
		        response.getAdultCount(), response.getChildCount());

		return response;
		
	    //return firestationService.getFirestationResponse(stationNumber);
	}
	
}