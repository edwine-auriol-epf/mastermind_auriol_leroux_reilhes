/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mastermind;

import mastermind.modele.*;
import java.util.Scanner;
import java.util.Random;

public class Main {

    // Afficher une ligne du plateau
    public static void afficherLigne(int numero, Essaie essai) {

        if (essai == null) {
            System.out.println(numero + "        . . . .      -    -");
        }
        else {
            String code = essai.getProposition().getCode();

            System.out.println(numero + "        "
                    + code.charAt(0) + " "
                    + code.charAt(1) + " "
                    + code.charAt(2) + " "
                    + code.charAt(3) + "      "
                    + essai.getResultat().getBienPlaces() + "    "
                    + essai.getResultat().getMalPlaces());
        }
    }

    // Afficher les 10 lignes du plateau
    public static void afficherPlateau(Partie partie) {

        System.out.println();
        System.out.println("Essai   Proposition   BP   MP");

        for (int i = 0; i < 10; i++) {

            if (i < partie.getNombreEssais()) {
                afficherLigne(i + 1, partie.getEssai(i));
            }
            else {
                afficherLigne(i + 1, null);
            }
        }
    }

    // Programme principal
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Choisir le secret
        boolean demo = args.length > 0 && "-demo".equals(args[0]);

        Combinaison secret;

        if (demo) {
            secret = new Combinaison("RBRV");
        }
        else {
            secret = Combinaison.tirer(new Random());
        }

        // Créer la partie
        Partie partie = new Partie(secret);

        // Boucle du jeu
        while (true) {

            afficherPlateau(partie);

            System.out.println();
            System.out.println("Essais utilises : "
                    + partie.getNombreEssais() + "/10");

            // Vérifier si la partie est terminée
            if (partie.estTerminee()) {

                if (partie.getEtat().equals("gagnee")) {
                    System.out.println("Bravo ! Vous avez gagne !");
                }
                else {
                    System.out.println("Dommage ! Vous avez perdu !");
                }

                System.out.println("Le secret est : "
                        + partie.getSecretRevele());

                break;
            }

            // Demander une proposition
            System.out.println();
            System.out.println("Couleurs possibles : R, B, V, J, O, M");
            System.out.println("Entrez quatre couleurs : ");

            if (!scanner.hasNextLine()) {
                break;
            }

            String saisie = scanner.nextLine();

            // Vérifier la proposition
            if (!partie.proposer(saisie)) {
                System.out.println(
                        "Entrez quatre couleurs parmi R, B, V, J, O, M");
            }
        }

        scanner.close();
    }
}

