package CodePoo;

//import de HashMap
import java.util.HashMap;

//Classe de test de TeenagerTest
public class EssaiMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<CriterionName, Criterion> requirements = new HashMap<>();
        requirements.put(CriterionName.GUEST_ANIMAL_ALLERGY, new Criterion("maybe", "GUEST_ANIMAL_ALLERGY"));
        requirements.put(CriterionName.PAIR_GENDER, new Criterion("none", "PAIR_GENDER"));
        requirements.put(CriterionName.HISTORY, new Criterion("other", "HISTORY"));

		Teenager t1 = new Teenager("Dalthu","Tanjin","ITALY","2009-06-22","","no","no","vegetarian","vegetarian,nonuts","female","female","same",requirements);
		System.out.println(t1.toString());
		t1.purgeInvalideRequirement();
		System.out.println(t1.toString());
		System.out.println(t1.getRequirements().size());
	}

}
