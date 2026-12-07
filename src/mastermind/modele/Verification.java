/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;
import java.util.Random;


/**
 *
 * @author Claire
 */
public class Verification {

    public static void main(String[] args) {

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
       System.out.println(Combinaison.estValide(c1.getCode()));
       
    }
    
}
