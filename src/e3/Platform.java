package e3;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.BufferedReader;
import fr.ulille.but.sae2_02.graphes.*;
import java.io.FileWriter;

//A FAIRE
//Il faudrait que dans platform il n'y ait acun attribut, et que tout soit stocké dans la sérialisation, sinon elle est inutile.
//Il faudrait ensuite que AffectationUtil (méthod weight) utilise cette sérialisation


//Classe qui servira à faire la jonction entre le csv et le code ou à implémenter une interface humain-machien.
public class Platform {
	public static ArrayList<Sejours> history=deSerialization("historique");
	
	public Platform(ArrayList<Sejours> history) {
		Platform.history=history;
	}
	
	public static void ajouterSejour(Sejours sejour) {
		Platform.history.add(sejour);
	}
	
	public static void retirerSejour(Sejours sejour) {
		Platform.history.remove(sejour);
	}
	
	public static ArrayList<Sejours> getHistory(){
		return Platform.history;
	}
	
	//renvoie l'année la plus récente ou un séjour à eu lieu.
	public static int getLastYear() {
		Sejours SejourMostRecentAnnee=Platform.history.get(0);
		for (Sejours sejour : Platform.history) {
	        if (sejour.getAnnee() > SejourMostRecentAnnee.getAnnee()) {
	        	SejourMostRecentAnnee = sejour;
	        }
	    }
		return SejourMostRecentAnnee.getAnnee();
	}
	
	//Renvoie la liste des Sejours ayant eu lieu l'année donnée en paramètres
	public static ArrayList<Sejours> getSejours(int year){
		ArrayList<Sejours> Sejours = new ArrayList<Sejours>();
		for (Sejours sejour : Platform.history) {
	        if (sejour.getAnnee()==year) {
	        	Sejours.add(sejour);
	        }
	    }
		return Sejours;
	}
	
	//Renvoie la liste des séhours qui se sont passé récemment
	public static ArrayList<Sejours> getRecentsSejours(){
		return getSejours(getLastYear());
	}
	
	//Renvoie l'arrete la plus récente contenant l'adolescent passé en paramètre, sinon renvoie null.
	public static Arete<Teenager> getTeenRecentSejour(Teenager t) {
		ArrayList<Sejours> RecentsSejours = getRecentsSejours();
		for (Sejours sejour : RecentsSejours) {
	        if (sejour.getArete(t)!=null) {
	        	return sejour.getArete(t);
	        }
	    }
		return null;
	}
	
	
	
	//Gestion des CSV
	public static String StringTabToString(String[] tab) {
		StringBuilder sb = new StringBuilder();
		for(int i = 0; i<tab.length;i++) {
			sb.append("("+tab[i]+")");
		}
		return sb.toString();
	}
	
	//Sous méthode de CSVtoTeenagers qui prend une ligne du csv découpé en un tableau de String et l'utilise pour créer un teenager.
	public static Teenager createTeen(String[] cutter) {
		HashMap<CriterionName, Criterion> conditions = new HashMap<CriterionName, Criterion>();
		conditions.put(CriterionName.HOBBIES, new Criterion(cutter[4],"HOBBIES"));
		conditions.put(CriterionName.GUEST_ANIMAL_ALLERGY, new Criterion(cutter[5],"GUEST_ANIMAL_ALLERGY"));
		conditions.put(CriterionName.HOST_HAS_ANIMAL, new Criterion(cutter[6],"HOST_HAS_ANIMAL"));
		conditions.put(CriterionName.GUEST_FOOD, new Criterion(cutter[7],"GUEST_FOOD"));
		conditions.put(CriterionName.HOST_FOOD, new Criterion(cutter[8],"HOST_FOOD"));
		conditions.put(CriterionName.PAIR_GENDER, new Criterion(cutter[10],"PAIR_GENDER"));
		conditions.put(CriterionName.HISTORY, new Criterion(cutter[11],"HISTORY"));
		return new Teenager(cutter[0], cutter[1], cutter[2], cutter[3], cutter[9], conditions);
	}
	
	//Convertit le CSV en une ArrayList de Teenagers)
	public static void CSVtoTEENAGERS(String pathFile) {
		ArrayList<Teenager> listTeens = new ArrayList<Teenager>();
		String[] cutter = new String[12];
		try(BufferedReader buff = new BufferedReader(new FileReader(pathFile))){
			String line = buff.readLine();
			line = buff.readLine();	//Passer l'entête
			while(line!=null) {
				cutter=line.split(";",-1);
				//System.out.println("Ligne"+cptLigne+":"+line+"\nTestCutter:"+StringTabToString(cutter));
				listTeens.add(createTeen(cutter));
				line = buff.readLine();
			}
			//System.out.println(listTeens);
			
		}catch(FileNotFoundException fnfe) {
			System.out.println("FileNotFoundException in class Platform -> method chargerCSV:"+fnfe.getMessage());
		}catch(IOException ioe) {
			System.out.println("IOException in class Platform -> method chargerCSV:"+ioe.getMessage());
		}catch (ArrayIndexOutOfBoundsException aioobe) {
				System.out.println("ArrayIndexOutOfBoundsException in class Platform -> method chargerCSV:"+aioobe.getMessage());
		}catch(Exception e) {
			System.out.println("Exception in class Platform -> method chargerCSV:"+e.getMessage());
		}
	}
	
	//Convertit les résultat en CSV (version lourde)
	public static void resultToCSV(List<Arete<Teenager>> appariements, String fileName) {
		try (FileWriter writer = new FileWriter(System.getProperty("user.dir")+"/csv/"+fileName+".csv")) {
            // Écriture de l'en-tête du CSV si nécessaire
            writer.write("T1-FORENAME,T1-NAME,T1-COUNTRY,T1-BIRTH_DATE,T1-HOBBIES,T1-GUEST_ANIMAL_ALLERGY,T1-HOST_HAS_ANIMAL,T1-GUEST_FOOD,T1-HOST_FOOD,T1-GENDER,T1-PAIR_GENDER,T1-HISTORY,T2-FORENAME,T2-NAME,T2-COUNTRY,T2-BIRTH_DATE,T2-HOBBIES,T2-GUEST_ANIMAL_ALLERGY,T2-HOST_HAS_ANIMAL,T2-GUEST_FOOD,T2-HOST_FOOD,T2-GENDER,T2-PAIR_GENDER,T2-HISTORY,COST\n");
            
            Teenager t1;
            Teenager t2;
            double cost;
            // Écriture des objets dans le CSV
            for (Arete<Teenager> duo : appariements) {
            	t1 = duo.getExtremite1();
            	t2 = duo.getExtremite2();
            	cost = duo.getPoids();
                writer.write(t1.getForename()+";"+t1.getName()+";"+t1.getCountry()+";"+t1.getBirthDate()+";"+(t1.getCriterionValue(CriterionName.HOBBIES))+";"+(t1.getCriterionValue(CriterionName.GUEST_ANIMAL_ALLERGY))+";"+(t1.getCriterionValue(CriterionName.HOST_HAS_ANIMAL))+";"+(t1.getCriterionValue(CriterionName.GUEST_FOOD))+";"+(t1.getCriterionValue(CriterionName.HOST_FOOD))+";"+(t1.getGender())+";"+(t1.getCriterionValue(CriterionName.PAIR_GENDER))+";"+(t1.getCriterionValue(CriterionName.HISTORY))+";"+t2.getForename()+";"+t2.getName()+";"+t2.getCountry()+";"+t2.getBirthDate()+";"+(t2.getCriterionValue(CriterionName.HOBBIES))+";"+(t2.getCriterionValue(CriterionName.GUEST_ANIMAL_ALLERGY))+";"+(t2.getCriterionValue(CriterionName.HOST_HAS_ANIMAL))+";"+(t2.getCriterionValue(CriterionName.GUEST_FOOD))+";"+(t2.getCriterionValue(CriterionName.HOST_FOOD))+";"+(t2.getGender())+";"+(t2.getCriterionValue(CriterionName.PAIR_GENDER))+";"+(t2.getCriterionValue(CriterionName.HISTORY))+";"+cost+"\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
	}
	
	//Convertit les résultat en CSV (version simplifié)
	public static void resultToCSV_ligth(List<Arete<Teenager>> appariements, String fileName) {
		try (FileWriter writer = new FileWriter(System.getProperty("user.dir")+"/csv/"+fileName+".csv")) {
            // Écriture de l'en-tête du CSV si nécessaire
            writer.write("T1-FORENAME;T1-NAME;T1-COUNTRY;T2-FORENAME;T2-NAME;T2-COUNTRY;COST\n");
            Teenager t1;
            Teenager t2;
            double cost;
            // Écriture des objets dans le CSV
            for (Arete<Teenager> duo : appariements) {
            	t1 = duo.getExtremite1();
            	t2 = duo.getExtremite2();
            	cost = duo.getPoids();
            	writer.write(t1.getForename()+";"+t1.getName()+";"+t1.getCountry()+";"+t2.getForename()+";"+t2.getName()+";"+t2.getCountry()+";"+cost+"\n");
            	System.out.println("Le fichier CSV "+fileName+" a été généré avec succès.");
            }
        } catch (IOException e) {
        	System.out.println("Le fichier CSV "+fileName+"n'a pas pu être généré.");
            e.printStackTrace();
        }
	}
	
	//Convertit l'historique en fichier binaire sérialisé.
	public static void serialization(String fileName) {
		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(System.getProperty("user.dir")+"/bin/"+fileName))) {
            oos.writeObject(Platform.history);
            System.out.println("L'historique a été sauvegardé avec succès.");
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("L'historique n'a pas pu être sauvegardé.");
        }catch (Exception e) {
        	System.out.println("Exception : L'historique n'a pas pu être sauvegardé.");
            e.printStackTrace();
        }
	}
	
	//Prend un fichier binaire sérialisé et en renvoie une arrayList<Sejours>.
	public static ArrayList<Sejours> deSerialization(String fileName) {
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(System.getProperty("user.dir")+"/bin/"+fileName))) {
			ArrayList<Sejours> temp = (ArrayList<Sejours>) ois.readObject(); //A voir
            System.out.println("L'historique a été chargé avec succès.");
            return temp;
		}catch (FileNotFoundException fnfe) {
			 System.out.println("FileNotFoundException : L'historique n'a pas pu être chargé.");
	         fnfe.printStackTrace();
	         return new ArrayList<Sejours>();
        } catch (IOException ioe)   {
            System.out.println("IOException : L'historique n'a pas pu être chargé.");
            ioe.printStackTrace();
            return new ArrayList<Sejours>();
        } catch (ClassNotFoundException clfe) {
            System.out.println("ClassNotFoundException : L'historique n'a pas pu être chargé.");
        	clfe.printStackTrace();
        	return new ArrayList<Sejours>();
        } catch (Exception e) {
        	System.out.println("Exception : L'historique n'a pas pu être chargé.");
            e.printStackTrace();
            return new ArrayList<Sejours>();
        }
	}
	
	
}
