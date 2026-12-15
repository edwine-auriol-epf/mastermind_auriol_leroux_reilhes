/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;
import java.util.ArrayList;

/**
 *
 * @author Claire
 */
public class Partie {
    
    private Combinaison secret;
    private ArrayList<Essaie> essais;
    private String etat;

    public static final int MAX_ESSAIS = 10;
    
    
    // Constructeur
    public Partie(Combinaison secret) {
        this.secret = secret;
        this.essais = new ArrayList<>();
        this.etat = "en cours";
    }

    // Proposer une combinaison
    public boolean proposer(String saisie) {

        // Vérifier si la partie est terminée
        if (estTerminee()) {
            return false;
        }

        // Vérifier si la saisie est valide
        if (!Combinaison.estValide(saisie)) {
            return false;
        }

        // Créer la combinaison proposée
        Combinaison proposition = new Combinaison(Combinaison.normaliser(saisie));

        // Évaluer la proposition
        Resultat resultat = Evaluateur.evaluer(secret, proposition);

        // Créer et enregistrer l'essai
        Essaie essai = new Essaie(proposition, resultat);
        essais.add(essai);

        // Vérifier si le joueur a gagné
        if (resultat.getBienPlaces() == 4) {
            etat = "gagnee";
        }

        // Vérifier si le joueur a épuisé ses essais
        else if (getNombreEssais() == MAX_ESSAIS) {
            etat = "perdue";
        }

        return true;
    }

    // Retourner le nombre d'essais
    public int getNombreEssais() {
        return essais.size();
    }

    // Retourner un essai précis
    public Essaie getEssai(int i) {
        return essais.get(i);
    }

    // Retourner l'état de la partie
    public String getEtat() {
        return etat;
    }

    // Vérifier si la partie est terminée
    public boolean estTerminee() {
        if(etat.equals("gagnee") || etat.equals("perdue")){
            return true;
        }
        else{
            return false;
        }
    }

    // Révéler le secret uniquement à la fin
    public String getSecretRevele() {
        if (estTerminee()) {
            return secret.getCode();
        } 
        else {
            return "????";
        }
    }
    
}
