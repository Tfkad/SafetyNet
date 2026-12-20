package Com.SafetyNet.DTO;

import java.util.List;

/**
 * Objet de transfert de données (DTO) représentant la réponse complète
 * de l'endpoint GET /firestation.
 *
 * Cette classe regroupe les informations que l'API doit retourner
 * lorsqu'un utilisateur recherche les habitants desservis par une caserne.
 *
 * La réponse contient :
 * - la liste des personnes desservies par la caserne ;
 * - le nombre total d'adultes ;
 * - le nombre total d'enfants âgés de 18 ans ou moins.
 *
 * Elle permet de structurer la réponse JSON renvoyée automatiquement
 * par Spring Boot à partir de cet objet Java.
 */
public class FirestationResponseDTO {

    /**
     * Liste des personnes desservies par la caserne.
     * Chaque personne est représentée par un FirestationPersonDTO.
     */
    private List<FirestationPersonDTO> persons;

    /** Nombre d'adultes desservis par la caserne. */
    private int adultCount;

    /** Nombre d'enfants âgés de 18 ans ou moins desservis par la caserne. */
    private int childCount;

    /**
     * Construit la réponse de l'endpoint GET /firestation.
     *
     * Les trois informations nécessaires à la réponse sont transmises
     * au constructeur afin d'initialiser les attributs de l'objet.
     *
     * @param persons liste des personnes desservies par la caserne
     * @param adultCount nombre total d'adultes
     * @param childCount nombre total d'enfants
     */
    public FirestationResponseDTO(List<FirestationPersonDTO> persons,
            int adultCount, int childCount) {
        this.persons = persons;
        this.adultCount = adultCount;
        this.childCount = childCount;
    }

    /**
     * Retourne la liste des personnes desservies par la caserne.
     *
     * @return liste des personnes sous forme de DTO
     */
    public List<FirestationPersonDTO> getPersons() {
        return persons;
    }

    /**
     * Retourne le nombre total d'adultes.
     *
     * @return nombre d'adultes
     */
    public int getAdultCount() {
        return adultCount;
    }

    /**
     * Retourne le nombre total d'enfants.
     *
     * @return nombre d'enfants
     */
    public int getChildCount() {
        return childCount;
    }
}
