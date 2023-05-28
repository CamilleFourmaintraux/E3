package e3;

//import java.time.Period;
import java.util.HashMap;
import java.util.ArrayList;
import java.io.ObjectOutputStream;
import java.io.FileOutputStream;

import java.io.IOException;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.File;

//Classe de test de TeenagerTest
public class EssaiMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//System.out.println("Working Directory = " + System.getProperty("user.dir"));
		//Platform.CSVtoTEENAGERS(System.getProperty("user.dir")+"/csv/adosAleatoires.csv");
		Teenager test =  new Teenager("Dalthu","Tanjin","ITALY","2009-06-22","female",new HashMap<>());
		System.out.println(test);
		
		System.out.println(test);
		
		/*HashMap<CriterionName, Criterion> requirements = new HashMap<>();
		HashMap<CriterionName, Criterion> requirements2 = new HashMap<>();
        requirements.put(CriterionName.GUEST_ANIMAL_ALLERGY, new Criterion("maybe", "GUEST_ANIMAL_ALLERGY"));
        requirements.put(CriterionName.PAIR_GENDER, new Criterion("none", "PAIR_GENDER"));
        requirements.put(CriterionName.HISTORY, new Criterion("other", "HISTORY"));
        requirements.put(CriterionName.HOBBIES, new Criterion("reading,gaming", "HOBBIES"));
        requirements.put(CriterionName.HOST_FOOD, new Criterion("", "HOST_FOOD"));

        requirements2.put(CriterionName.HOBBIES, new Criterion("reading", "HOBBIES"));
        requirements2.put(CriterionName.GUEST_FOOD, new Criterion("nonuts", "GUEST_FOOD"));

		Teenager t1 = new Teenager("Dalthu","Tanjin","ITALY","2009-06-22","female",new HashMap<>());
		Teenager t2 = new Teenager("Dalthu","Tanjin","ITALY","2010-01-15","female",requirements2);
		t1.compatibleWithGuest(t2);/*
		
		/*System.out.println(t1.toString());
		t1.purgeInvalideRequirement();
		System.out.println(t1.toString());
		String[] test = t1.getCriterion(CriterionName.HOST_FOOD).getValue().split(",");
		String[] test2 = t2.getCriterion(CriterionName.GUEST_FOOD).getValue().split(",");
		for(int i=0; i<test.length;i++) {
			System.out.println("-"+test[i]+"\n");
		}
		System.out.println("--------------------");
		for(int i=0; i<test2.length;i++) {
			System.out.println("-"+test2[i]+"\n"); 
		}
		System.out.println(t1.nbrHobbiesCommun(t2));
		System.out.println(t1.nbrFoodForGuest(t2)==test2.length);
		Period period = Period.between(t1.getBirthDate(), t2.getBirthDate());
		int years = Math.abs(period.getYears());
	    int months = Math.abs(period.getMonths());
	    int days = Math.abs(period.getDays());
		System.out.println(period);
		System.out.println(years);
		System.out.println(months);
		System.out.println(days);*/
	}

}
