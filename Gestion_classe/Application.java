package Gestion_classe;

import java.util.Scanner;

public class Application {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Classe classe = new Classe("L1 Informatique");

        int choix;

        do{

            System.out.println("\n===== MENU =====");
            System.out.println("1. Ajouter un étudiant");
            System.out.println("2. Afficher tous");
            System.out.println("3. Afficher les admis");
            System.out.println("4. Afficher le major");
            System.out.println("5. Trier par note");
            System.out.println("0. Quitter");

            System.out.print("Choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch(choix){

                case 1:

                    System.out.print("Matricule : ");
                    String matricule = sc.nextLine();

                    System.out.print("Nom : ");
                    String nom = sc.nextLine();

                    System.out.print("Prénom : ");
                    String prenom = sc.nextLine();

                    System.out.print("Note : ");
                    double note = sc.nextDouble();

                    Etudiant e = new Etudiant(nom,prenom,matricule,note);

                    classe.ajouterEtudiant(e);

                    break;

                case 2:

                    classe.afficherListe();

                    break;

                case 3:

                    classe.afficherAdmis();

                    break;

                case 4:

                    System.out.println(classe.getMajor());

                    break;

                case 5:

                    classe.trierParNote();

                    System.out.println("Tri effectué.");

                    break;

                case 0:

                    System.out.println("Au revoir.");

                    break;

                default:

                    System.out.println("Choix invalide.");

            }

        }while(choix!=0);

        sc.close();

    }

}