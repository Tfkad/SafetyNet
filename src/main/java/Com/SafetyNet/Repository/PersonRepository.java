package Com.SafetyNet.Repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import Com.SafetyNet.Model.Person;

/**
 * Repository chargé de gérer les accès aux données des personnes.
 *
 * Cette classe centralise les opérations de recherche, d'ajout,
 * de modification et de suppression des personnes.
 *
 * Les données sont actuellement stockées en mémoire et chargées
 * depuis le fichier data.json par DataLoader.
 */
@Repository
public class PersonRepository {

    /**
     * Composant permettant d'accéder aux données chargées
     * depuis le fichier JSON.
     */
    private final DataLoader dataLoader;

    /**
     * Constructeur permettant d'injecter DataLoader.
     *
     * @param dataLoader composant de chargement des données
     */
    public PersonRepository(DataLoader dataLoader) {
        this.dataLoader = dataLoader;
    }

    /**
     * Récupère la liste complète des personnes.
     *
     * @return liste de toutes les personnes
     */
    public List<Person> findAll() {
        return dataLoader.getPersons();
    }

    /**
     * Recherche les personnes habitant à une adresse donnée.
     *
     * @param address adresse recherchée
     * @return liste des personnes habitant à cette adresse
     */
    public List<Person> findByAddress(String address) {
        return dataLoader.getPersons().stream()
                .filter(person ->
                        person.getAddress().equalsIgnoreCase(address))
                .toList();
    }

    /**
     * Recherche une personne à partir de son prénom et de son nom.
     *
     * @param firstName prénom recherché
     * @param lastName nom recherché
     * @return personne trouvée ou null si aucune correspondance
     */
    public Person findByFirstNameAndLastName(
            String firstName, String lastName) {

        return dataLoader.getPersons().stream()
                .filter(person ->
                        person.getFirstName().equalsIgnoreCase(firstName)
                        && person.getLastName().equalsIgnoreCase(lastName))
                .findFirst()
                .orElse(null);
    }

    /**
     * Recherche toutes les personnes portant un même nom.
     *
     * @param lastName nom recherché
     * @return liste des personnes portant ce nom
     */
    public List<Person> findByLastName(String lastName) {
        return dataLoader.getPersons().stream()
                .filter(person ->
                        person.getLastName().equalsIgnoreCase(lastName))
                .toList();
    }

    /**
     * Recherche les personnes habitant dans une ville donnée.
     *
     * @param city ville recherchée
     * @return liste des personnes habitant dans cette ville
     */
    public List<Person> findByCity(String city) {
        return dataLoader.getPersons().stream()
                .filter(person ->
                        person.getCity().equalsIgnoreCase(city))
                .toList();
    }

    /**
     * Ajoute une nouvelle personne à la liste.
     *
     * @param person personne à ajouter
     */
    public void save(Person person) {
        dataLoader.getPersons().add(person);
    }

    /**
     * Modifie les informations d'une personne existante.
     * Le prénom et le nom servent à identifier la personne.
     *
     * @param updatedPerson personne contenant les nouvelles informations
     * @return true si la personne a été trouvée et modifiée,
     *         false sinon
     */
    public boolean update(Person updatedPerson) {

        Person existingPerson = findByFirstNameAndLastName(
                updatedPerson.getFirstName(),
                updatedPerson.getLastName());

        if (existingPerson == null) {
            return false;
        }

        existingPerson.setAddress(updatedPerson.getAddress());
        existingPerson.setCity(updatedPerson.getCity());
        existingPerson.setZip(updatedPerson.getZip());
        existingPerson.setPhone(updatedPerson.getPhone());
        existingPerson.setEmail(updatedPerson.getEmail());

        return true;
    }

    /**
     * Supprime une personne à partir de son prénom et de son nom.
     *
     * @param firstName prénom de la personne
     * @param lastName nom de la personne
     * @return true si une personne a été supprimée, false sinon
     */
    public boolean deleteByFirstNameAndLastName(
            String firstName, String lastName) {

        return dataLoader.getPersons().removeIf(person ->
                person.getFirstName().equalsIgnoreCase(firstName)
                && person.getLastName().equalsIgnoreCase(lastName));
    }
}
