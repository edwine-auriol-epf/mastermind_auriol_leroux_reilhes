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
public class Combinaison {
    
    private String code;
    public static final String COULEURS = "RBVJOM";
    public Combinaison (String code){
        this.code=code;
        
    }
    
    public String getCode(){
        return code;
    }
    
    public String couleurA(int position) {
    return code.substring(position, position + 1);
    // récupère une seule lettre sous forme de String
    }
    
    
    public static String normaliser(String saisie) {
        if (saisie==null){
            return "";
        }
        return saisie.replace(" ", "").toUpperCase(); //toUpperCase = transforme toutes les lettres en majuscules
    }

   
    public static boolean estValide(String saisie) {
        String code = normaliser(saisie);
        
        if (code.length() !=4){
            return false;
        }
        
        for (int i=0; i<4; i++){
            
            String lettre = code.substring(i, i+1);
            
            if (COULEURS.indexOf(lettre)==-1){
                return false;
            }
        }
        
        return true;
    }
    
    public static Combinaison tirer(Random hasard) {
        
        String code="";
        
        for (int i=0; i<4; i++){
            int position = hasard.nextInt(COULEURS.length()); 
            //choisit un nb aléatoire entre 0 inclus et la longueur exclue dans le nb de couleur disponible
            
            char lettre = COULEURS.charAt(position);
            
            code += lettre;
            }
        
            return new Combinaison(code);
        }
}
