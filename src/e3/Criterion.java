package e3;

//classe à jour P00v2

// classe représentant un critère
public class Criterion {
	//Valeur que le critère "inspectera", sera fournie par le fichier csv.
	private String value;
	// Correspond au Nom du critère
    private String label;
    
    // crée un critère en prenant deux string en paramètres 
    public Criterion(String value, String label) {
        this.value = value;
        this.label = label;
    }

    //Renvoie la valeur du critère
    public String getValue() {
        return value;
    }
    
    //Renvoie le label du critère
    public String getLabel() {
        return label;
    }
    
    //Renvoie le Nom du Critère associé à ce Critère dans l'enum CriterionName
    public CriterionName getCriterionName() {
        return CriterionName.valueOf(label);
    }
    
    //Cette méthode isValid() renvoie un boolena et ne prend pas de paramètres. Permet de déterminer si le critère est valide et conforme aux attentes.
    public boolean isValid() {
        char type = this.getCriterionName().getType();
        try {
        	if (type == 'T') {
            	if(this.getCriterionName()==CriterionName.PAIR_GENDER) return (value.equals("male")||value.equals("female")||value.equals("other"));
            	if(this.getCriterionName()==CriterionName.HISTORY) return (value.equals("same")||value.equals("other")||value.equals(""));
            	//if(this.getCriterionName()==CriterionName.GUEST_FOOD) return (value.equals("vegetarian")||value.equals("nonuts")||value.equals(""));
            	//if(this.getCriterionName()==CriterionName.HOST_FOOD) return (value.equals("vegetarian")||value.equals("nonuts")||value.equals(""));
            	
            	return value instanceof String;
            } else if (type == 'N') {
                return value instanceof String;
            } else if (type == 'B') {
                return (value=="yes"||value=="no");
            }
        }
        catch(Exception e) {
        	System.out.println("Exeption : isValid() in Criterion");
        	return false;
        }
        return false;
    }
    
    //Méthode toString() pour afficher le critère.
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.label);
        sb.append(": ");
        sb.append(this.value);
        sb.append("\n");
        return sb.toString();
    }
    
    
    
}
