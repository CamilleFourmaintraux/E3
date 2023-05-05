package CodePoo;

//imports
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

//Classe de test de Teenager
public class TeenagerTest {
	
	//teste si le constructeur de teenager fonctionne correctement
	@Test
    public void testTeenagerConstructor() {
        // crée un teenager manuellement et avec le constructeur puis les compare pour voir si ils sont bien identiques.
        String forename = "John";
        String name = "Doe";
        String country = "USA";
        String birthDate = "2004-01-10";
        String hobbies = "reading,basketball";
        String guestAnimalAllergy = "yes";
        String hostHasAnimals = "no";
        String guestFood = "vegetarian";
        String hostFood = "";
        String gender = "male";
        String pairGender = "female";
        String history = "same";
        HashMap<CriterionName, Criterion> requirements = new HashMap<>();
        requirements.put(CriterionName.GUEST_ANIMAL_ALLERGY, new Criterion("yes", "GUEST_ANIMAL_ALLERGY"));
        requirements.put(CriterionName.PAIR_GENDER, new Criterion("female", "PAIR_GENDER"));
        requirements.put(CriterionName.HISTORY, new Criterion("other", "HISTORY"));

        // crée un teenager avec le constructeur
        Teenager teenager = new Teenager(forename, name, country, birthDate, hobbies, guestAnimalAllergy, hostHasAnimals,
                guestFood, hostFood, gender, pairGender, history, requirements);

        // vérifie que le teenager créé manuellement et que le teenager créé par le constructeur donne les mêmes résultats.
        assertEquals(forename, teenager.getForename());
        assertEquals(name, teenager.getName());
        assertEquals(country, teenager.getCountry());
        assertEquals(birthDate, teenager.getBirthDate());
        assertEquals(hobbies, teenager.getHobbies());
        assertEquals(guestAnimalAllergy, teenager.getGuestAnimalAllergy());
        assertEquals(hostHasAnimals, teenager.getHostHasAnimals());
        assertEquals(guestFood, teenager.getGuestFood());
        assertEquals(hostFood, teenager.getHostFood());
        assertEquals(gender, teenager.getGender());
        assertEquals(pairGender, teenager.getPairGender());
        assertEquals(history, teenager.getHistory());
        assertEquals(requirements, teenager.getRequirements());
    }
	
	//Teste si la méthode CompatibleWithGuest() fonctionne correctement
	@Test
	public void testCompatibleWithGuest() {
        // Crée un ado hôte
        Teenager host = new Teenager("John", "Doe", "USA", "2006-05-15", "reading,basketball", "no","yes", "", "vegetarian", "male", "female", "", new HashMap<>());

        // crée un ado invité
        Teenager guest = new Teenager("Jane", "Smith", "UK", "2005-01-21", "swimming,movies", "no","no", "", "", "female", "male", "", new HashMap<>());
        
        Teenager guest2 = new Teenager("Dalthu","Tanjin","ITALY","2009-06-22","gaming","yes","no","nonuts","vegetarian,nonuts","female","female","same",new HashMap<CriterionName, Criterion>());
        
        // test qui vérifie qu'ils sont bien compatible.
        assertEquals(true, host.compatibleWithGuest(guest));
        
     // test qui vérifie que le 2eme invité est bel et bien imcompatible avec l'hôte.
        assertEquals(false, host.compatibleWithGuest(guest2));
    }
	
	
	// Teste si la méthode purgeInvaliderequirement() fonctionne correctement
	@Test
	public void testPurgeInvaliderequirement() {

	    // Création d'un teenager avec des critères valides et invalides
	    HashMap<CriterionName, Criterion> requirements = new HashMap<>();
        requirements.put(CriterionName.GUEST_ANIMAL_ALLERGY, new Criterion("maybe", "GUEST_ANIMAL_ALLERGY"));
        requirements.put(CriterionName.PAIR_GENDER, new Criterion("none", "PAIR_GENDER"));
        requirements.put(CriterionName.HISTORY, new Criterion("other", "HISTORY"));

	    Teenager t = new Teenager("John", "Doe", "USA", "2001-01-01", "Gaming","no", "no", "vegetarian", "vegetarian", "male", "female", "other",requirements);

	    // Vérification que tous les critères sont présents avant la purge
	    assertEquals(3, t.getRequirements().size());

	    // Suppression des critères invalides
	    t.purgeInvalideRequirement();

	    // Vérification que seuls les critères valides sont présents après la purge
	    assertEquals(1, t.getRequirements().size());
	    assertTrue(t.getRequirements().containsKey(CriterionName.HISTORY));
	    System.out.println(requirements.toString());
	}

	
}
