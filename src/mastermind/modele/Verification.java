/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;
import java.util.Random;
import java.util.Arrays;
import java.util.ArrayList;


/**
 *
 * @author Claire
 */
public class Verification {
    
    static void afficherLigne(int numero,Essaie essai){
        if (essai == null) {
            System.out.println(numero + "       ....       -    -");
        } 
        
        else {
            System.out.println(numero + "       "
                    + essai.getProposition().getCode()
                    + "       "
                    + essai.getResultat().getBienPlaces()
                    + "    "
                    + essai.getResultat().getMalPlaces());
        }
    }

    public static void main(String[] args) {
        
        /*
        System.out.print(Combinaison.COULEURS.charAt(0));
        System.out.print(Combinaison.COULEURS.charAt(5));

        System.out.print(Combinaison.COULEURS.indexOf("B"));
        System.out.print(Combinaison.COULEURS.indexOf("M"));
        System.out.print(Combinaison.COULEURS.indexOf("X"));
        
        System.out.println();
        
        System.out.println(Combinaison.normaliser("r b r v"));
        System.out.println(Combinaison.normaliser("rrrr"));
        System.out.println(Combinaison.normaliser(null));
        
        System.out.println();

        System.out.println(Combinaison.estValide("r b r v"));
        System.out.println(Combinaison.estValide("RRRR"));
        System.out.println(Combinaison.estValide("RBR"));
        System.out.println(Combinaison.estValide("RBRVX"));
        System.out.println(Combinaison.estValide("R ?RV"));
        System.out.println(Combinaison.estValide(""));
        
        System.out.println();
        
        
       Random r1 = new Random(12); //Créer générateur aléatoire
       Random r2 = new Random(12);
       
       Combinaison c1 = Combinaison.tirer(r1); //Utiliser ce générateur pour tirer une combinaison
       Combinaison c2 = Combinaison.tirer(r2);
       
       System.out.println(c1.equals(c2));
       System.out.println(Combinaison.estValide(c1.getCode())); */
       
    /*    
    //teste du programme d'Evaluateur
        String secret = "RBRV";
        String proposition = "BRVR";

        int bienPlaces = 0;
        int malPlaces = 0;

        // Tableaux des couleurs restantes
        int[] resteSecret = new int[6];
        int[] resteProposition = new int[6];

        for (int i = 0; i < 4; i++) {

            char couleurSecret = secret.charAt(i);
            char couleurProposition = proposition.charAt(i);

            if (couleurSecret == couleurProposition) {

                bienPlaces++;

            } else {

                int indiceSecret =
                    Combinaison.COULEURS.indexOf(
                        String.valueOf(couleurSecret));

                int indiceProposition =
                    Combinaison.COULEURS.indexOf(
                        String.valueOf(couleurProposition));

                resteSecret[indiceSecret]++;
                resteProposition[indiceProposition]++;
            }
        }
        
        for (int i=0; i<resteSecret.length; i++){
            malPlaces+= Math.min(resteSecret[i], resteProposition[i]);
        }

        System.out.println("BP = " + bienPlaces);
        System.out.println("MP = " + malPlaces);

        System.out.println("Secret restant : "+ Arrays.toString(resteSecret));

        System.out.println("Proposition restante : "+ Arrays.toString(resteProposition));
    }*/
        /*
        String[] secrets = {"RBRV", "RBRV", "RBRV","RBRV", "RBRV", "RBVJ","RRBB", "RRRR", "RBVJ"};

        String[] propositions = {"RBRV", "JJOO", "RRRR","BRRR", "BRVR", "BBOO","BBRR", "RBBB", "RBVM"};

        for (int i = 0; i < secrets.length; i++) {

        Combinaison secret = new Combinaison(secrets[i]);
        Combinaison proposition = new Combinaison(propositions[i]);

        Resultat resultat = Evaluateur.evaluer(secret, proposition);

        System.out.println( secrets[i] + " / " + propositions[i]+ " : "
            + resultat.getBienPlaces() + " BP / "+ resultat.getMalPlaces() + " MP");
        }
        System.out.println();*/
        
        /*
        String[] secret = {"RBRV"};
        String[] propositions = {"BRRR","JJOO","BRRR"};
        
        for (int i = 0; i < propositions.length; i++) {

        Combinaison Secret = new Combinaison(secret[0]);
        Combinaison Proposition = new Combinaison(propositions[i]);

        Resultat resultat = Evaluateur.evaluer(Secret, Proposition);

        System.out.println("("+resultat.getBienPlaces()+","+resultat.getMalPlaces()+")");
        }
        
        on ne peut jamais avoir 3BP et 1MP car le dernier est soit faux sois bon mais ne peut pas être bon et mal placé.
        Après trois exacts, il reste une seule position. Si les deux dernières couleurs sont égales, on a 4 BP ; si elles diffèrent, on a 3 BP et 0 MP.
        */
        
        
        Combinaison secret = new Combinaison("RBRV");
        
        ArrayList<Essaie> historique = new ArrayList<>();
        
        Combinaison c1 = new Combinaison("JJOO");
        Resultat r1 = Evaluateur.evaluer(secret, c1);
        Essaie e1 = new Essaie(c1,r1);
        historique.add(e1);
        
        Combinaison c2 = new Combinaison("RRRR");
        Resultat r2 = Evaluateur.evaluer(secret, c2);
        Essaie e2 = new Essaie(c2,r2);
        historique.add(e2);
        
        Combinaison c3 = new Combinaison("BRRR");
        Resultat r3 = Evaluateur.evaluer(secret, c3);
        Essaie e3 = new Essaie(c3,r3);
        historique.add(e3);      
        
        Essaie deux = historique.get(1);
        
        System.out.println("Essai 2 : code : "+ deux.getProposition().getCode());
        System.out.println("Essai 2 : BP : "+ deux.getResultat().getBienPlaces());
        System.out.println("Essai 2 : MP : "+ deux.getResultat().getMalPlaces());
        
        
        for (int i = 0; i < 10; i++) {

            if (i < historique.size()) {
                afficherLigne(i + 1, historique.get(i));
            } else {
                afficherLigne(i + 1, null);
            }
        }
        
        Partie p = new Partie(new Combinaison("RBRV"));

        System.out.println(p.getSecretRevele());

        System.out.println(p.proposer("XYZ"));
        System.out.println(p.getNombreEssais());

        System.out.println(p.proposer("b r r r"));
        System.out.println(p.getNombreEssais());
        
        System.out.println();
        
        Partie p2 = new Partie(new Combinaison("RBRV"));

        for (int i = 0; i < 9; i++) {
            p.proposer("JJOO");
        }

        p2.proposer("RBRV");

        System.out.println(p2.getEtat());
        System.out.println(p2.getNombreEssais());
        System.out.println(p2.getSecretRevele());

        System.out.println(p2.proposer("JJOO"));
        
        System.out.println();
    
        Partie p3 = new Partie(new Combinaison("RBRV"));

        for (int i = 0; i < 10; i++) {
           p3.proposer("JJOO");
        }

        System.out.println(p3.getEtat());
        System.out.println(p3.getNombreEssais());
        System.out.println(p3.getSecretRevele());
    }
}
