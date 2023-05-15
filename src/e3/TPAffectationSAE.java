package CodePoo;
import fr.ulille.but.sae2_02.graphes.*;
import java.util.ArrayList;
import java.util.List;

//Classe temporaire en attendant de faire la partie graphe
public class TPAffectationSAE {
	public static GrapheNonOrienteValue<String> initGraphTPSAE(){
		GrapheNonOrienteValue<String> graphe = new GrapheNonOrienteValue<String>();
		String alpha="A";
		String omega = "W";
		graphe.ajouterSommet(alpha);
		graphe.ajouterSommet(omega);
		graphe.ajouterSommet("B");
		graphe.ajouterSommet("C");
		graphe.ajouterSommet("D");
		graphe.ajouterSommet("X");
		graphe.ajouterSommet("Y");
		graphe.ajouterSommet("Z");
		graphe.ajouterArete(alpha, omega, 13);
		graphe.ajouterArete(alpha, "X", 4);
		graphe.ajouterArete(alpha, "Y", 7);
		graphe.ajouterArete(alpha, "Z", 6);
		graphe.ajouterArete("B", omega, 1);
		graphe.ajouterArete("B", "X", 11);
		graphe.ajouterArete("B", "Y", 5);
		graphe.ajouterArete("B", "Z", 4);
		graphe.ajouterArete("C", omega, 6);
		graphe.ajouterArete("C", "X", 7);
		graphe.ajouterArete("C", "Y", 2);
		graphe.ajouterArete("C", "Z", 8);
		graphe.ajouterArete("D", omega, 1);
		graphe.ajouterArete("D", "X", 3);
		graphe.ajouterArete("D", "Y", 5);
		graphe.ajouterArete("D", "Z", 9);
		return graphe; 
	}
	public static void main(String[] args) {
		GrapheNonOrienteValue<String> graphe = initGraphTPSAE();
		//GrapheNonOrienteValue<String> graphe = new GrapheNonOrienteValue<String>();
		ArrayList<String> partie1 = new ArrayList<String>();
		partie1.add("A");
		partie1.add("B");
		partie1.add("C");
		partie1.add("D");
		ArrayList<String> partie2 = new ArrayList<String>();
		partie2.add("W");
		partie2.add("X");
		partie2.add("Y");
		partie2.add("Z");
		CalculAffectation<String> calcul = new CalculAffectation<String>(graphe,partie1,partie2);
		List<Arete<String>> resultat = calcul.calculerAffectation();
		System.out.println("\nAffichage du graphe :");
		System.out.println(graphe);
		System.out.println("\nRésulat du calcul :");
		System.out.println(resultat);
		System.out.println("\nCoût :"+calcul.getCout());
	}
}