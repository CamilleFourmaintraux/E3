package CodePoo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Iterator;

//Classe codant un teenager
public class Teenager {
	private String forename;
	private String name;
	private String country;
	private String birthDate;
	private String hobbies;
	private String guestAnimalAllergy;
	private String hostHasAnimals;
	private String guestFood;
	private String hostFood;
	private String gender;
	private String pairGender;
	private String history;
	private HashMap<CriterionName, Criterion> requirements;
	
	// constructeur de teenager
	public Teenager(String forename, String name, String country, String birthDate,
			String hobbies, String guestAnimalAllergy, String hosthasAnimals,
			String guestFood, String hostFood, String gender,
			String pairGender, String history, HashMap<CriterionName, Criterion> requirements) {
		this.forename = forename;
		this.name = name;
		this.country = country;
		this.birthDate = birthDate;
		this.hobbies = hobbies;
		this.guestAnimalAllergy = guestAnimalAllergy;
		this.hostHasAnimals = hosthasAnimals;
		this.guestFood = guestFood;
		this.hostFood = hostFood;
		this.gender = gender;
	 	this.pairGender = pairGender;
	 	this.history = history;
	 	this.requirements = requirements;
	}
	
	// getForeName() ne prend pas de paramètres et renvoie un String.
	public String getForename() {
        return forename;
    }

	// getName() ne prend pas de paramètres et renvoie un String
    public String getName() {
        return name;
    }
    
 // getCountry()ne prend pas de paramètres et renvoie un String
    public String getCountry() {
        return country;
    }

 // getBirthDate() ne prend pas de paramètres et renvoie un String
    public String getBirthDate() {
        return birthDate;
    }

 // getHobbies() ne prend pas de paramètres et renvoie un String
    public String getHobbies() {
        return hobbies;
    }

 // getGuestAnimalAllergy(p ne prend pas de paramètres et renvoie un String
    public String getGuestAnimalAllergy() {
        return guestAnimalAllergy;
    }

 // gethostHasAnimals() ne prend pas de paramètres et renvoie un String
    public String getHostHasAnimals() {
        return hostHasAnimals;
    }

 // getGuestFood() ne prend pas de paramètres et renvoie un String
    public String getGuestFood() {
        return guestFood;
    }

 // getHostFood() ne prend pas de paramètres et renvoie un String
    public String getHostFood() {
        return hostFood;
    }

 // getGender() ne prend pas de paramètres et renvoie un String
    public String getGender() {
        return gender;
    }

 // getPairGender() ne prend pas de paramètres et renvoie un String
    public String getPairGender() {
        return pairGender;
    }

 // getHistory() ne prend pas de paramètres et renvoie un String
    public String getHistory() {
        return history;
    }
    
    //Renvoie les requirments soit une Map<CriterionName, Criterion>
    public Map<CriterionName, Criterion> getRequirements() {
        return requirements;
    }
	
    //renvoie le criterion associé au criterionName donné en paramètre
	public Criterion getCriterion(CriterionName name) {
		return requirements.get(name);
	}
	
	//Vérifie qu'un criterionName est une clé dans requirements
	public boolean hasCriterion(CriterionName name) {
		return requirements.containsKey(name);
	}
	
	//Ajoute un couple(criterionNAme,Criterion) dans requirements
	public void addCriterion(CriterionName criterionName,Criterion criterion) {
		requirements.put(criterionName, criterion);
	}
	
	//Cette méthode prend e nparamètre un autre adolescent et vérifie qu'ils soient compatible
	public boolean compatibleWithGuest(Teenager t) {
		if (this.history.equals("other") || t.history.equals("other")) return false;
		if (this.hostFood.equals("") && !t.guestFood.equals("")) return false;
		if (this.hostHasAnimals.equals("yes") && t.guestAnimalAllergy.equals("yes")) return false;
		return true;
	}
	
	// Cette méthode ne prend pas de paramètres et ne renvoie rien, elle retire tous les critères de requirements qui ne sont pas valides.
	public void purgeInvalideRequirement() {
        Iterator<Map.Entry<CriterionName, Criterion>> iter = requirements.entrySet().iterator();
        while (iter.hasNext()) {
            Map.Entry<CriterionName, Criterion> entry = iter.next();
            if (!entry.getValue().isValid()) {
                iter.remove();
            }
        }
    }
	
	//Méthode toString temporaire, elle n'affiche que requirements pour le moment.
	@Override
	public String toString() {
	    StringBuilder sb = new StringBuilder();
	    sb.append("Requirements:\n");

	    for (Map.Entry<CriterionName, Criterion> entry : requirements.entrySet()) {
	        sb.append(entry.getValue().toString()).append("\n"); //sb.append(entry.getKey()).append(": ")...
	    }

	    return sb.toString();
	}
}
