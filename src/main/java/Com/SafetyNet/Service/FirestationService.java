package Com.SafetyNet.Service;

import java.util.List;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Service;

import Com.SafetyNet.Repository.DataLoader;
import Com.SafetyNet.Model.Person;
import Com.SafetyNet.Model.MedicalRecord;
import Com.SafetyNet.DTO.FirestationPersonDTO;
import Com.SafetyNet.DTO.FirestationResponse;

@Service
public class FirestationService {

    private final DataLoader dataLoader;

    public FirestationService(DataLoader dataLoader) {
        this.dataLoader = dataLoader;
    }
    
    public List<String> getAdressesParCaserne(String stationNumber) {

        return dataLoader.getFirestations().stream()
                .filter(firestation ->
                        firestation.getStation().equals(stationNumber))
                .map(firestation -> firestation.getAddress())
                .toList();
    }

    public List<Person> getPersonnesParCaserne(String stationNumber) {
        List<String> adresses = getAdressesParCaserne(stationNumber);
        return dataLoader.getPersons().stream()
                .filter(person -> adresses.contains(person.getAddress()))
                .toList();
    }
    
    public int calculerAge(String birthdate) {
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("MM/dd/yyyy");

        LocalDate dateNaissance =
                LocalDate.parse(birthdate, formatter);

        return Period.between(dateNaissance, LocalDate.now()).getYears();
    }
    
    public MedicalRecord trouverDossierMedical(Person person) {
        return dataLoader.getMedicalrecords().stream()
                .filter(record ->
                        record.getFirstName().equals(person.getFirstName())
                        && record.getLastName().equals(person.getLastName()))
                .findFirst()
                .orElse(null);
    }
    
    public int compterEnfants(List<Person> personnes) {
        return (int) personnes.stream()
                .filter(person -> {
                    MedicalRecord record = trouverDossierMedical(person);
                    return record != null
                            && calculerAge(record.getBirthdate()) <= 18;
                })
                .count();
    }
    
    public int compterAdultes(List<Person> personnes) {
        return (int) personnes.stream()
                .filter(person -> {
                    MedicalRecord record = trouverDossierMedical(person);
                    return record != null
                            && calculerAge(record.getBirthdate()) > 18;
                })
                .count();
    }
    
    public FirestationPersonDTO convertirEnDTO(Person person) {
        return new FirestationPersonDTO(
                person.getFirstName(),
                person.getLastName(),
                person.getAddress(),
                person.getPhone()
        );
    }
    
    public FirestationResponse getFirestationResponse(String stationNumber) {
        List<Person> personnes = getPersonnesParCaserne(stationNumber);

        List<FirestationPersonDTO> personnesDTO = personnes.stream()
                .map(this::convertirEnDTO)
                .toList();

        int nombreAdultes = compterAdultes(personnes);
        int nombreEnfants = compterEnfants(personnes);

        return new FirestationResponse(
                personnesDTO,
                nombreAdultes,
                nombreEnfants
        );
    }
    
}