package CodePoo;

//Tout les Critères possibles
public enum CriterionName{
	GUEST_ANIMAL_ALLERGY('B'),
    HOST_HAS_ANIMAL('B'),
    GUEST_FOOD('T'),
    HOST_FOOD('T'),
    HOBBIES('T'),
    PAIR_GENDER('T'),
    GENDER('T'),
    HISTORY('T');
	
	//Associe un caractere aux critères pour désigner le type que l'on attend d'eux
    private final char TYPE;
    
    //Constructeur
    CriterionName(char type) {
        this.TYPE = type;
    }
    
    //Renvoie  un caractère correspondant au type du critère
    public char getType() {
        return TYPE;
    }
}

