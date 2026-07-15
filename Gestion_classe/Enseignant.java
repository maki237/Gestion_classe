package Gestion_classe;

public class Enseignant extends Personne {

    private String grade;

    public Enseignant(String nom, String prenom, String grade) {

        super(nom, prenom);

        this.grade = grade;
    }

    @Override
    public String getRole() {
        return "Enseignant";
    }

    public String getGrade() {
        return grade;
    }
}