package e3;

//imports
import org.junit.jupiter.api.Test;

//import fr.ulille.but.sae2_02.graphes.Arete;
import fr.ulille.but.sae2_02.graphes.CalculAffectation;
import fr.ulille.but.sae2_02.graphes.GrapheNonOrienteValue;

//import org.junit.jupiter.api.BeforeEach;
//import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
//import static org.junit.jupiter.api.Assertions.assertFalse;
//import java.time.LocalDate;
import java.util.ArrayList;
//import java.util.ArrayList;
import java.util.HashMap;
//import java.util.List;

//classe à jour GRAPHE-v1

//Classe de test de Teenager
public class AffectationUtilTest {
	@Test
    public void testGraphCreatorV1() {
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
        
		GrapheNonOrienteValue<Teenager> graphe = AffectationUtil.initExampleGraphV1(A,B,C,X,Y,Z);
		
		ArrayList<Teenager> partie1 = new ArrayList<Teenager>();
		partie1.add(A);
		partie1.add(B);
		partie1.add(C);
		ArrayList<Teenager> partie2 = new ArrayList<Teenager>();
		partie2.add(X);
		partie2.add(Y);
		partie2.add(Z);
		CalculAffectation<Teenager> calcul = new CalculAffectation<Teenager>(graphe,partie1,partie2);
		calcul.calculerAffectation();
		System.out.println("\nCout:"+calcul.getCout());
		System.out.println(graphe);
		assertTrue(50.0==calcul.getCout());
	}
}
