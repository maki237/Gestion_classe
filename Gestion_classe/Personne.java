package Gestion_classe;

public abstract class Personne {

	protected String nom;
	protected String prenom;
	
	 // Constructeur
    public Personne(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
    }

    // Méthode abstraite
    public abstract String getRole();


    }