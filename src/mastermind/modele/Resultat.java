/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

/**
 *
 * @author Claire
 */
public class Resultat {
    private int bienPlaces;
    private int malPlaces;
    
    public Resultat(int bienPlaces,int malPlaces){
        this.bienPlaces=bienPlaces; //transfore en objet
        this.malPlaces=malPlaces;
    }
    
    public int getBienPlaces(){ //mémorise le nombre de couleurs bien placées
        return bienPlaces;
    }
    
    public int getMalPlaces(){ //mémorise le nombre de couleurs mal placées
        return malPlaces;
    }

}

