/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

/**
 *
 * @author Claire
 */
public class Evaluateur {
    public static Resultat evaluer(Combinaison secret, Combinaison proposition){
        int bienPlaces = 0;
        int malPlaces =0;
        
        int[] resteSecret = new int[6]; //création tableau de 6 case pour chaque couleur
        int[] resteProposition = new int[6];
        
        
        for (int i=0; i<4; i++){
            String couleurSecret = secret.couleurA(i); //récupérer la couleur à chaque position
            String couleurProposition = proposition.couleurA(i);
            
            if (couleurSecret.equals(couleurProposition)){
                bienPlaces++;
            }
            
            else{ // garder en mémoire pour la suite
                int indiceSecret = Combinaison.COULEURS.indexOf(couleurSecret);
                int indiceProposition= Combinaison.COULEURS.indexOf(couleurProposition);
                //trouve la position de la couleur et la stock dans l'indice prévue a cette lettre
                // ex: tableau: indice0 = "R", donc si couleurSecret = "R", indexOf =0, indiceSecret=0
                
                resteSecret[indiceSecret]++;
                resteProposition[indiceProposition]++;
            }
        }
        
        for (int i=0; i<resteSecret.length; i++){
            malPlaces+= Math.min(resteSecret[i], resteProposition[i]);
        }
        
        return new Resultat(bienPlaces, malPlaces);
    }
}
