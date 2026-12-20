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

/**
 * Repository chargé de lire et de charger les données de l'application
 * depuis le fichier data.json.
 *
 * Ce composant utilise Jackson pour convertir le contenu JSON en objets Java.
 * Les données chargées sont ensuite conservées en mémoire afin de permettre
 * aux différents services de l'application d'y accéder.
 *
 * Les trois catégories de données gérées sont :
 * - les personnes ;
 * - les correspondances entre les adresses et les casernes ;
 * - les dossiers médicaux.
 *
 * L'annotation @Repository permet à Spring de détecter automatiquement
 * cette classe et de la rendre disponible pour l'injection de dépendances.
 */
@Repository
public class DataLoader {

    /**
     * Liste des personnes enregistrées dans le fichier data.json.
     */
    private List<Person> persons;

    /**
     * Liste des correspondances entre les adresses et les numéros
     * des casernes de pompiers.
     */
    private List<Firestation> firestations;

    /**
     * Liste des dossiers médicaux contenant les dates de naissance,
     * les traitements médicamenteux et les allergies des personnes.
     */
    private List<MedicalRecord> medicalrecords;

    /**
     * Charge les données du fichier data.json au démarrage de l'application.
     *
     * Le constructeur effectue les opérations suivantes :
     * 1. Crée un ObjectMapper pour lire le fichier JSON.
     * 2. Récupère le fichier data.json depuis le classpath de l'application.
     * 3. Convertit son contenu en objet DataWrapper.
     * 4. Récupère les trois listes de données et les conserve en mémoire.
     * 5. Ferme le flux de lecture du fichier.
     *
     * @throws IOException si le fichier JSON est introuvable, inaccessible
     *                     ou si son contenu ne peut pas être correctement lu
     */
    public DataLoader() throws IOException {

        // Création de l'objet chargé de convertir le JSON en objets Java.
        ObjectMapper mapper = new ObjectMapper();

        // Récupération du fichier data.json présent dans les ressources.
        InputStream inputStream =
                new ClassPathResource("data.json").getInputStream();

        // Conversion du contenu JSON en objet DataWrapper.
        DataWrapper data = mapper.readValue(inputStream, DataWrapper.class);

        // Stockage des différentes listes dans les attributs du repository.
        this.persons = data.getPersons();
        this.firestations = data.getFirestations();
        this.medicalrecords = data.getMedicalrecords();

        // Fermeture du flux après la lecture du fichier.
        inputStream.close();
    }

    /**
     * Retourne le nombre total de personnes chargées depuis data.json.
     *
     * Cette méthode peut notamment être utilisée pour vérifier
     * que les données ont bien été chargées.
     *
     * @return nombre de personnes présentes dans la liste persons
     */
    public int getNombrePersonnes() {
        return persons.size();
    }

    /**
     * Retourne la liste complète des personnes enregistrées.
     *
     * @return liste des objets Person chargés depuis le fichier JSON
     */
    public List<Person> getPersons() {
        return persons;
    }

    /**
     * Retourne la liste des correspondances entre les adresses
     * et les numéros des casernes de pompiers.
     *
     * @return liste des objets Firestation chargés depuis le fichier JSON
     */
    public List<Firestation> getFirestations() {
        return firestations;
    }

    /**
     * Retourne la liste complète des dossiers médicaux enregistrés.
     *
     * @return liste des objets MedicalRecord chargés depuis le fichier JSON
     */
    public List<MedicalRecord> getMedicalrecords() {
        return medicalrecords;
    }
}
