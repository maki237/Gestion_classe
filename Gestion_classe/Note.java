package Gestion_classe;
import java.util.*;
public class Note {

	private  Matiere matiere;
	private  double valeur;
	

		    public Note(Matiere matiere, double valeur) {
		        this.matiere = matiere;
		        this.valeur = valeur;
		    }

		    public double getNotePonderee() {
		        return valeur * matiere.getCoefficient();
}
}