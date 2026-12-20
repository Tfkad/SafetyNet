package Com.SafetyNet.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import Com.SafetyNet.Repository.PersonRepository;

/**
 * Contrôleur chargé de gérer les endpoints de test de l'application SafetyNet.
 *
 * Il permet de vérifier le fonctionnement du serveur et la réception
 * des requêtes HTTP.
 */
@RestController
public class HomeController {

    private final PersonRepository personRepository;

    /**
     * Initialise le contrôleur avec le repository des personnes.
     *
     * @param personRepository accès aux données des personnes
     */
    public HomeController(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    /**
     * Vérifie que le serveur Web fonctionne.
     *
     * @return message confirmant le fonctionnement du serveur
     */
    @GetMapping("/test")
    public String test() {
        return "Félicitations ! Le serveur Web SafetyNet fonctionne.";
    }

    /**
     * Vérifie la réception d'une requête HTTP POST.
     *
     * @param message contenu transmis dans la requête
     * @return message confirmant la réception
     */
    @PostMapping("/test")
    public String testPost(@RequestBody String message) {
        return "Message reçu par le serveur : " + message;
    }

    /**
     * Vérifie la récupération des paramètres transmis dans l'URL.
     *
     * @param nom nom de la personne
     * @param prenom prénom de la personne
     * @return message de bienvenue
     */
    @GetMapping("/test/bonjour")
    public String testGet(
            @RequestParam String nom,
            @RequestParam String prenom) {

        return "Bonjour " + prenom + " " + nom
                + ", bienvenue dans SafetyNet !";
    }

    /**
     * Vérifie que les personnes ont été correctement chargées.
     *
     * @return nombre de personnes présentes dans le repository
     */
    @GetMapping("/test/data")
    public String testData() {
        return "Nombre de personnes chargées : "
                + personRepository.findAll().size();
    }
}