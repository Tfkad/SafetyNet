package Com.SafetyNet.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import Com.SafetyNet.Repository.DataLoader;

@RestController
public class HomeController {
	
	private final DataLoader dataLoader;

	public HomeController(DataLoader dataLoader) {
	    this.dataLoader = dataLoader;
	}

	  // Test GET
	@GetMapping("/test")
    public String test() {
        return "Félicitations ! Le serveur Web SafetyNet fonctionne.";
    }
	
	  // Test POST
    @PostMapping("/test")
    public String testPost(@RequestBody String message) {
        return "Message reçu par le serveur : " + message;
    }
    
    @GetMapping("/test/bonjour")
    public String testGet(
            @RequestParam String nom,
            @RequestParam String prenom) {

        return "Bonjour " + prenom + " " + nom
                + ", bienvenue dans SafetyNet !";
    }
    
    @GetMapping("/test/data")
    public String testData() {
        return "Nombre de personnes chargées : "
                + dataLoader.getNombrePersonnes();
    }
    
}
