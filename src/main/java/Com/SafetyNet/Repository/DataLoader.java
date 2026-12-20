package Com.SafetyNet.Repository;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.core.io.ClassPathResource;

import tools.jackson.databind.ObjectMapper;

import Com.SafetyNet.Model.Person;
import Com.SafetyNet.Model.Firestation;
import Com.SafetyNet.Model.MedicalRecord;
import Com.SafetyNet.Model.DataWrapper;

@Repository
public class DataLoader {

    private List<Person> persons;
    private List<Firestation> firestations;
    private List<MedicalRecord> medicalrecords;

    public DataLoader() throws IOException {

        ObjectMapper mapper = new ObjectMapper();

        InputStream inputStream =
                new ClassPathResource("data.json").getInputStream();

        DataWrapper data = mapper.readValue(inputStream, DataWrapper.class);

        this.persons = data.getPersons();
        this.firestations = data.getFirestations();
        this.medicalrecords = data.getMedicalrecords();

        inputStream.close();
    }
    
    public int getNombrePersonnes() {
        return persons.size();
    }
    
    public List<Person> getPersons() {
        return persons;
    }

    public List<Firestation> getFirestations() {
        return firestations;
    }

    public List<MedicalRecord> getMedicalrecords() {
        return medicalrecords;
    }

}
