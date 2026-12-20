package Com.SafetyNet.DTO;

import java.util.List;
import Com.SafetyNet.DTO.FirestationPersonDTO;

public class FirestationResponse {

	private List<FirestationPersonDTO> persons;
	private int adultCount;
	private int childCount;
	
	public FirestationResponse(List<FirestationPersonDTO> persons,
	        int adultCount, int childCount) {
	    this.persons = persons;
	    this.adultCount = adultCount;
	    this.childCount = childCount;
	}
	
	public List<FirestationPersonDTO> getPersons() {
	    return persons;
	}

	public int getAdultCount() {
	    return adultCount;
	}

	public int getChildCount() {
	    return childCount;
	}
	
}
