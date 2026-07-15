package Gestion_classe;

public class Etudiant extends Personne implements Evaluable {

    private String matricule;
    private double note;

    public Etudiant(String nom, String prenom, String matricule, double note) {

        super(nom, prenom);

        this.matricule = matricule;
        this.note = note;
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public double getNote() {
        return note;
    }

    public void setNote(double note) {

        if(note >= 0 && note <= 20){

            this.note = note;

        }else{

            System.out.println("Erreur : Note invalide");

        }
    }

    @Override
    public String getRole() {
        return "Etudiant";
    }

    @Override
    public boolean estAdmis() {

        return note >= 10;

    }

    @Override
    public String getMention() {

        if(note >= 16){

            return "Excellent";

        }else if(note >= 14){

            return "Bien";

        }else if(note >= 10){

            return "Passable";

        }else{

            return "Insuffisant";

        }
    }

    @Override
    public String toString() {

        return "Matricule : " + matricule +
                "\nNom : " + nom +
                "\nPrénom : " + prenom +
                "\nNote : " + note +
                "\nMention : " + getMention();
    }

}