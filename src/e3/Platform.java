package e3;

import java.io.IOException;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.BufferedReader;

//Classe qui servira à quelque chose, probablement à faire la jonction entre le csv et le code ou à implémenter une interface humain-machien.
public class Platform {
	//Gestion des CSV
	void chargerCSV(String pathFile) {
		try(BufferedReader buff = new BufferedReader(new FileReader(pathFile))){
			String line = buff.readLine();
			while(line!=null) {
				line = buff.readLine();
			}
			
		}catch(FileNotFoundException fnfe) {
			System.out.println("FileNotFoundException in class Platform -> method chargerCSV"+fnfe.getMessage());
		}catch(IOException ioe) {
			System.out.println("IOException in class Platform -> method chargerCSV:"+ioe.getMessage());
		}
	}
	
}
