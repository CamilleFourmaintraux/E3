package CodePoo;
import fr.ulille.but.sae2_02.graphes.*;

import java.time.Period;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

//Classe temporaire en attendant de faire la partie graphe
public class AffectationUtil {
	public static GrapheNonOrienteValue<Teenager> initGraphV1(Teenager A, Teenager B, Teenager C, Teenager X, Teenager Y, Teenager Z){
		
		GrapheNonOrienteValue<Teenager> graphe = new GrapheNonOrienteValue<Teenager>();
		
		
		graphe.ajouterSommet(A);
		graphe.ajouterSommet(B);
		graphe.ajouterSommet(C);
		graphe.ajouterSommet(X);
		graphe.ajouterSommet(Y);
		graphe.ajouterSommet(Z);
		
		graphe.ajouterArete(A,X,weightV1(A,X));
		graphe.ajouterArete(A,Y,weightV1(A,Y));
		graphe.ajouterArete(A,Z,weightV1(A,Z));
		graphe.ajouterArete(B,X,weightV1(B,X));
		graphe.ajouterArete(B,Y,weightV1(B,Y));
		graphe.ajouterArete(B,Z,weightV1(B,Z));
		graphe.ajouterArete(C,X,weightV1(C,X));
		graphe.ajouterArete(C,Y,weightV1(C,Y));
		graphe.ajouterArete(C,Z,weightV1(C,Z));
		
		return graphe;
	}
	
/** Calcule le poids de l’arête entre host et visitor dans le graphe modèle.
* Doit faire appel à la méthode compatibleWithGuest(Teenager) de Teenager.
* Peut avoir d’autres paramètres si nécessaire.
*/
	public static double weight (Teenager host, Teenager guest) {
		double weight = 0.0;
		if(host.compatibleWithGuest(guest)) {
			weight+=host.nbrHobbiesCommun(guest)*10;
			Period period = Period.between(host.getBirthDate(), guest.getBirthDate());
			if(Math.abs(period.getYears())<2 && Math.abs(period.getMonths())<7) {
				weight+=15;
			}
			String hostPrefGender = host.getCriterion(CriterionName.PAIR_GENDER).getValue();
			String guestPrefGender = guest.getCriterion(CriterionName.PAIR_GENDER).getValue();
			if (hostPrefGender.equals(guest.getGender()) || hostPrefGender.equals("") ) {
				weight+=7.5;
			}
			if (guestPrefGender.equals(host.getGender()) || guestPrefGender.equals("") ) {
				weight+=7.5;	
			}
		}
		return weight;
	}
	
	//Méthode alternative de weight pour la version 1 du graphe
	public static double weightV1 (Teenager host, Teenager guest) {
		double weight = 0.0;
		if(host.compatibleWithGuestV1Graphe(guest)) { //Vérifie la contrainte des animaux
			weight+=host.nbrHobbiesCommun(guest)*10; //Calcule le score d'affinité à partir des hobbies 
		}
		return 20-weight;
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
		
		Teenager A = new Teenager("Adonia","A","FRANCE","2004-07-15","female",requirements1);
        Teenager B = new Teenager("Bellatrix","B","FRANCE","2004-07-15","female",requirements2);
        Teenager C = new Teenager("Callista","C","FRANCE","2004-07-15","female",requirements3);
        Teenager X = new Teenager("Xolag","X","ITALY","2004-07-15","male",requirements4);
		Teenager Y = new Teenager("Yak","Y","ITALY","2004-07-15","male",requirements5);
		Teenager Z = new Teenager("Zander","Z","ITALY","2004-07-15","male",requirements6);
        
		GrapheNonOrienteValue<Teenager> graphe = initGraphV1(A,B,C,X,Y,Z);
		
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
		System.out.println(resultat);
		System.out.println("\nCoût :"+calcul.getCout());
	}
	
}