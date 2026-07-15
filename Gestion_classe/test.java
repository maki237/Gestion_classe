package Gestion_classe;
import java.util.Scanner;
	        public class test {

	            public static void main(String[] args) {

	                Personne[] personnes = new Personne[2];

	                personnes[0] = new Etudiant("Nina", "Sirpa", "IAI001", 17);

	                personnes[1] = new Enseignant("marinette", "geraldine", "Professeur");

	                for (Personne p : personnes) {

	                    System.out.println("Nom : " + p.nom);
	                    System.out.println("Prénom : " + p.prenom);
	                    System.out.println("Rôle : " + p.getRole());
	                    System.out.println("---------------------");
	                }
	            }
	        
	    }
	
	
	