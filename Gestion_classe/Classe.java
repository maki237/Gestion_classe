package Gestion_classe;

public class Classe {

    // Attributs
    private String nomClasse;
    private Etudiant[] listeEtudiants;
    private int nbEtudiants;

    // Constructeur
    public Classe(String nomClasse) {

        this.nomClasse = nomClasse;
        this.listeEtudiants = new Etudiant[50];
        this.nbEtudiants = 0;
    }

    // Ajouter un étudiant
    public void ajouterEtudiant(Etudiant e) {

        if (nbEtudiants < listeEtudiants.length) {

            listeEtudiants[nbEtudiants] = e;
            nbEtudiants++;

            System.out.println("Etudiant ajouté avec succès.");

        } else {

            System.out.println("La classe est pleine.");

        }
    }

    // Afficher tous les étudiants
    public void afficherListe() {

        if (nbEtudiants == 0) {

            System.out.println("Aucun étudiant enregistré.");

            return;
        }

        for (int i = 0; i < nbEtudiants; i++) {

            System.out.println(listeEtudiants[i]);
            System.out.println("----------------------------");

        }

    }

    // Rechercher un étudiant par matricule
    public Etudiant rechercherEtudiant(String matricule) {

        for (int i = 0; i < nbEtudiants; i++) {

            if (listeEtudiants[i].getMatricule().equals(matricule)) {

                return listeEtudiants[i];

            }

        }

        return null;

    }

    // Calcul de la moyenne générale
    public double calculerMoyenneGenerale() {

        if (nbEtudiants == 0) {

            return 0;

        }

        double somme = 0;

        for (int i = 0; i < nbEtudiants; i++) {

            somme += listeEtudiants[i].getNote();

        }

        return somme / nbEtudiants;

    }

    // Afficher uniquement les étudiants admis
    public void afficherAdmis() {

        System.out.println("===== ETUDIANTS ADMIS =====");

        for (int i = 0; i < nbEtudiants; i++) {

            if (listeEtudiants[i].estAdmis()) {

                System.out.println(listeEtudiants[i]);
                System.out.println("-----------------------");

            }

        }

    }

    // Trier les étudiants par note (Tri à bulles)
    public void trierParNote() {

        for (int i = 0; i < nbEtudiants - 1; i++) {

            for (int j = 0; j < nbEtudiants - 1 - i; j++) {

                if (listeEtudiants[j].getNote() < listeEtudiants[j + 1].getNote()) {

                    Etudiant temp = listeEtudiants[j];

                    listeEtudiants[j] = listeEtudiants[j + 1];

                    listeEtudiants[j + 1] = temp;

                }

            }

        }

        System.out.println("Tri effectué avec succès.");

    }

    // Retourner le major de la classe
    public Etudiant getMajor() {

        if (nbEtudiants == 0) {

            return null;

        }

        Etudiant major = listeEtudiants[0];

        for (int i = 1; i < nbEtudiants; i++) {

            if (listeEtudiants[i].getNote() > major.getNote()) {

                major = listeEtudiants[i];

            }

        }

        return major;

    }

}