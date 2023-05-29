package e3;
import fr.ulille.but.sae2_02.graphes.*;
import java.util.HashMap;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

//classe à jour GRAPHE-v1

//Classe temporaire en attendant de faire la partie graphe
public class AffectationUtil {
	public static GrapheNonOrienteValue<Teenager> initExampleGraphV1(Teenager A, Teenager B, Teenager C, Teenager X, Teenager Y, Teenager Z){
		
		GrapheNonOrienteValue<Teenager> graphe = new GrapheNonOrienteValue<Teenager>();
		graphe.ajouterSommet(A);
		graphe.ajouterSommet(B);
		graphe.ajouterSommet(C);
		graphe.ajouterSommet(X);
		graphe.ajouterSommet(Y);
		graphe.ajouterSommet(Z);
		
		graphe.ajouterArete(A,X,weight(A,X));
		//System.out.println("\nTest coût AX"+weightV1(A,X));
		graphe.ajouterArete(A,Y,weight(A,Y));
		//System.out.println("\nTest coût AY"+weightV1(A,Y));
		graphe.ajouterArete(A,Z,weight(A,Z));
		//System.out.println("\nTest coût A,Z"+weightV1(A,Z));
		graphe.ajouterArete(B,X,weight(B,X));
		//System.out.println("\nTest coût B,X"+weightV1(B,X));
		graphe.ajouterArete(B,Y,weight(B,Y));
		//System.out.println("\nTest coût B,Y"+weightV1(B,Y));
		graphe.ajouterArete(B,Z,weight(B,Z));
		//System.out.println("\nTest coût B,Z"+weightV1(B,Z));
		graphe.ajouterArete(C,X,weight(C,X));
		//System.out.println("\nTest coût C,X"+weightV1(C,X));
		graphe.ajouterArete(C,Y,weight(C,Y));
		//System.out.println("\nTest coût C,Y"+weightV1(C,Y));
		graphe.ajouterArete(C,Z,weight(C,Z));
		//System.out.println("\nTest coût C,Z"+weightV1(C,Z));
		
		return graphe;
	}
	
/** Calcule le poids de l’arête entre host et visitor dans le graphe modèle.
* Doit faire appel à la méthode compatibleWithGuest(Teenager) de Teenager.
* Peut avoir d’autres paramètres si nécessaire.
*/
	
	// Calcule et renvoie le score de bonne entente entre deux adolescent. Plus le score est petit, mieux les adolescents s'entendent.
	//Avec 0 une entente parfaite et 100 un entente inexistante.
	public static double weight (Teenager host, Teenager guest) {
		try{
			double weight = 0;
			//ALLERGIES
			if (host.getCriterion(CriterionName.HOST_HAS_ANIMAL).getValue().equals("yes") && guest.getCriterion(CriterionName.GUEST_ANIMAL_ALLERGY).getValue().equals("yes")) {
				weight-=30;
			}
			//DIET
			weight -= 10*(guest.getCriterion(CriterionName.GUEST_FOOD).getValue().split(",").length-host.nbrFoodForGuest(guest));
			//HOBBIES
			weight+=host.nbrHobbiesCommun(guest)*10;
			//AGE
			Period period = Period.between(host.getBirthDate(), guest.getBirthDate());
			if(Math.abs(period.getYears())<2 && Math.abs(period.getMonths())<7) {
				weight+=15;
			}
			//HISTORY
			//Arete<Teenager> lastYear = Platform.getTeenRecentSejour(host);
			/*if(host.getCriterionValue(CriterionName.HISTORY).equals("same") && lastYear.getExtremite2().equals(guest) && guest.getCriterionValue(CriterionName.HISTORY).equals("same")) {
				weight+=50;
			}else if((host.getCriterionValue(CriterionName.HISTORY).equals("other")||guest.getCriterionValue(CriterionName.HISTORY).equals("other")) && lastYear.getExtremite2().equals(guest)) {
				weight-=50;
			} else if(host.getCriterionValue(CriterionName.HISTORY).equals("same") && lastYear.getExtremite2().getCriterionValue(CriterionName.HISTORY).equals("")&& lastYear.getExtremite2().equals(guest)) {
				weight+=10;
			} else if(host.getCriterionValue(CriterionName.HISTORY).equals("") && lastYear.getExtremite2().getCriterionValue(CriterionName.HISTORY).equals("same")&& lastYear.getExtremite2().equals(guest)) {
				weight+=10;
			}*/
			//GENDER
			String hostPrefGender = host.getCriterion(CriterionName.PAIR_GENDER).getValue();
			String guestPrefGender = guest.getCriterion(CriterionName.PAIR_GENDER).getValue();
			if (hostPrefGender.equals(guest.getGender()) || hostPrefGender.equals("") ) {
				weight+=7.5;
			}
			if (guestPrefGender.equals(host.getGender()) || guestPrefGender.equals("") ) {
				weight+=7.5;	
			}
			//RESULT
			return 100-weight;
		} catch (NullPointerException e) {
			if(!host.hasCriterion(CriterionName.HOST_FOOD)) {
				host.addCriterion(CriterionName.HOST_FOOD, new Criterion("","HOST_FOOD"));
				System.out.println("1");
			}
			if(!guest.hasCriterion(CriterionName.GUEST_FOOD)) {
				guest.addCriterion(CriterionName.GUEST_FOOD, new Criterion("","GUEST_FOOD"));
				System.out.println("2");
			}
			if(!host.hasCriterion(CriterionName.HOST_HAS_ANIMAL)) {
				host.addCriterion(CriterionName.HOST_HAS_ANIMAL, new Criterion("","HOST_HAS_ANIMAL"));
				System.out.println("3");
			}
			if(!guest.hasCriterion(CriterionName.GUEST_ANIMAL_ALLERGY)) {
				guest.addCriterion(CriterionName.GUEST_ANIMAL_ALLERGY, new Criterion("","GUEST_ANIMAL_ALLERGY"));
				System.out.println("4");
			}
			if(!host.hasCriterion(CriterionName.HOBBIES)) {
				host.addCriterion(CriterionName.HOBBIES, new Criterion("","HOBBIES"));
				System.out.println("5");
			}
			if(!guest.hasCriterion(CriterionName.HOBBIES)) {
				guest.addCriterion(CriterionName.HOBBIES, new Criterion("","HOBBIES"));
				System.out.println("6");
			}
			if(!host.hasCriterion(CriterionName.PAIR_GENDER)) {
				host.addCriterion(CriterionName.PAIR_GENDER, new Criterion("","PAIR_GENDER"));
				System.out.println("7");
			}
			if(!guest.hasCriterion(CriterionName.PAIR_GENDER)) {
				guest.addCriterion(CriterionName.PAIR_GENDER, new Criterion("","PAIR_GENDER"));
				System.out.println("8");
			}
			if(!host.hasCriterion(CriterionName.HISTORY)) {
				host.addCriterion(CriterionName.HISTORY, new Criterion("","HISTORY"));
				System.out.println("9");
			}
			if(!guest.hasCriterion(CriterionName.HISTORY)) {
				guest.addCriterion(CriterionName.HISTORY, new Criterion("","HISTORY"));
				System.out.println("10");
			}
			System.out.println("NullPointerExceptions : method weight in AffectationUtil (Missing Criterions) -> Retry");
			return 500;//weight(host,guest);
		}
		
	}
	
	//Méthode alternative de weight pour la version 1 du graphe
	public static double weightV1 (Teenager host, Teenager guest) {
		double weight = 10.0;
		if(host.compatibleWithGuestV1Graphe(guest)) { //Vérifie la contrainte des animaux
			weight+=host.nbrHobbiesCommun(guest)*10; //Calcule le score d'affinité à partir des hobbies 
		}
		return 40-weight;
	}
	
	/*GrapheNonOrienteValue<Teenager> graphe = new GrapheNonOrienteValue<Teenager>(); 
		graphe.ajouterSommet(host);
		graphe.ajouterSommet(guest);
		graphe.ajouterArete(host,guest, 13);*/
	 
	public static void main(String[] args) {
		
		HashMap<CriterionName, Criterion> requirements1 = new HashMap<>();
		HashMap<CriterionName, Criterion> requirements2 = new HashMap<>();
		HashMap<CriterionName, Criterion> requirements3 = new HashMap<>();
		HashMap<CriterionName, Criterion> requirements4 = new HashMap<>();
		HashMap<CriterionName, Criterion> requirements5 = new HashMap<>();
		HashMap<CriterionName, Criterion> requirements6 = new HashMap<>();
        
		requirements1.put(CriterionName.GUEST_ANIMAL_ALLERGY, new Criterion("no", "GUEST_ANIMAL_ALLERGY"));
        requirements2.put(CriterionName.GUEST_ANIMAL_ALLERGY, new Criterion("yes", "GUEST_ANIMAL_ALLERGY"));
        requirements3.put(CriterionName.GUEST_ANIMAL_ALLERGY, new Criterion("no", "GUEST_ANIMAL_ALLERGY"));
        requirements4.put(CriterionName.GUEST_ANIMAL_ALLERGY, new Criterion("no", "GUEST_ANIMAL_ALLERGY"));
        requirements5.put(CriterionName.GUEST_ANIMAL_ALLERGY, new Criterion("no", "GUEST_ANIMAL_ALLERGY"));
        requirements6.put(CriterionName.GUEST_ANIMAL_ALLERGY, new Criterion("no", "GUEST_ANIMAL_ALLERGY"));
        
        requirements1.put(CriterionName.HOST_HAS_ANIMAL, new Criterion("no", "GUEST_ANIMAL_ALLERGY"));
        requirements2.put(CriterionName.HOST_HAS_ANIMAL, new Criterion("no", "GUEST_ANIMAL_ALLERGY"));
        requirements3.put(CriterionName.HOST_HAS_ANIMAL, new Criterion("no", "GUEST_ANIMAL_ALLERGY"));
        requirements4.put(CriterionName.HOST_HAS_ANIMAL, new Criterion("no", "GUEST_ANIMAL_ALLERGY"));
        requirements5.put(CriterionName.HOST_HAS_ANIMAL, new Criterion("yes", "GUEST_ANIMAL_ALLERGY"));
        requirements6.put(CriterionName.HOST_HAS_ANIMAL, new Criterion("no", "GUEST_ANIMAL_ALLERGY"));
        
        requirements1.put(CriterionName.HOBBIES, new Criterion("sports,technology", "HOBBIES"));
        requirements2.put(CriterionName.HOBBIES, new Criterion("culture,science", "HOBBIES"));
        requirements3.put(CriterionName.HOBBIES, new Criterion("science,reading", "HOBBIES"));
        requirements4.put(CriterionName.HOBBIES, new Criterion("culture,technology", "HOBBIES"));
        requirements5.put(CriterionName.HOBBIES, new Criterion("science,reading", "HOBBIES"));
        requirements6.put(CriterionName.HOBBIES, new Criterion("technology", "HOBBIES"));
        
        requirements1.put(CriterionName.HOST_FOOD, new Criterion("nonuts,vegetarian", "HOST_FOOD"));
        requirements2.put(CriterionName.HOST_FOOD, new Criterion("nonuts,vegetarian", "HOST_FOOD"));
        requirements3.put(CriterionName.HOST_FOOD, new Criterion("nonuts,vegetarian", "HOST_FOOD"));
        requirements4.put(CriterionName.HOST_FOOD, new Criterion("vegetarian", "HOST_FOOD"));
        requirements5.put(CriterionName.HOST_FOOD, new Criterion("", "HOST_FOOD"));
        requirements6.put(CriterionName.HOST_FOOD, new Criterion("vegetarian", "HOST_FOOD"));
        
        requirements1.put(CriterionName.GUEST_FOOD, new Criterion("nonuts,vegetarian", "GUEST_FOOD"));
        requirements2.put(CriterionName.GUEST_FOOD, new Criterion("nonuts", "GUEST_FOOD"));
        requirements3.put(CriterionName.GUEST_FOOD, new Criterion("", "GUEST_FOOD"));
        requirements4.put(CriterionName.GUEST_FOOD, new Criterion("", "GUEST_FOOD"));
        requirements5.put(CriterionName.GUEST_FOOD, new Criterion("", "GUEST_FOOD"));
        requirements6.put(CriterionName.GUEST_FOOD, new Criterion("vegetarian", "GUEST_FOOD"));
        
        requirements1.put(CriterionName.PAIR_GENDER, new Criterion("female", "PAIR_GENDER"));
        requirements2.put(CriterionName.PAIR_GENDER, new Criterion("male", "PAIR_GENDER"));
        requirements3.put(CriterionName.PAIR_GENDER, new Criterion("", "PAIR_GENDER"));
        requirements4.put(CriterionName.PAIR_GENDER, new Criterion("", "PAIR_GENDER"));
        requirements5.put(CriterionName.PAIR_GENDER, new Criterion("other", "PAIR_GENDER"));
        requirements6.put(CriterionName.PAIR_GENDER, new Criterion("female", "PAIR_GENDER"));
        
        requirements1.put(CriterionName.HISTORY, new Criterion("", "HISTORY"));
        requirements2.put(CriterionName.HISTORY, new Criterion("", "HISTORY"));
        requirements3.put(CriterionName.HISTORY, new Criterion("", "HISTORY"));
        requirements4.put(CriterionName.HISTORY, new Criterion("", "HISTORY"));
        requirements5.put(CriterionName.HISTORY, new Criterion("", "HISTORY"));
        requirements6.put(CriterionName.HISTORY, new Criterion("", "HISTORY"));
		
		Teenager A = new Teenager("Adonia","A","FRANCE","2004-07-15","female",requirements1);
        Teenager B = new Teenager("Bellatrix","B","FRANCE","2004-07-15","female",requirements2);
        Teenager C = new Teenager("Callista","C","FRANCE","2004-07-15","female",requirements3);
        Teenager X = new Teenager("Xolag","X","ITALY","2004-07-15","male",requirements4);
		Teenager Y = new Teenager("Yak","Y","ITALY","2004-07-15","male",requirements5);
		Teenager Z = new Teenager("Zander","Z","ITALY","2004-07-15","male",requirements6);
        
		GrapheNonOrienteValue<Teenager> graphe = initExampleGraphV1(A,B,C,X,Y,Z);
		
		ArrayList<Teenager> partie1 = new ArrayList<Teenager>();
		partie1.add(A);
		partie1.add(B);
		partie1.add(C);
		ArrayList<Teenager> partie2 = new ArrayList<Teenager>();
		partie2.add(X);
		partie2.add(Y);
		partie2.add(Z);
		CalculAffectation<Teenager> calcul = new CalculAffectation<Teenager>(graphe,partie1,partie2);
		List<Arete<Teenager>> resultat = calcul.calculerAffectation();
		System.out.println("\nAffichage du graphe :");
		System.out.println(graphe);
		System.out.println("\nRésulat du calcul :");
		System.out.println(resultat); //resultat est une List
		System.out.println("\nCoût :"+calcul.getCout());
		Platform.resultToCSV(resultat,"testMonCSV");
		//Autre idée de Test : List du résultat en String puis tester avec le String attendu
	}
	
}


//List<Arete<Teenager>> resultat = calcul.calculerAffectation(); //COmment afficher le résultat.
//System.out.println(resultat);