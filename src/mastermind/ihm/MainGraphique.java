/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.ihm;

import javax.swing.SwingUtilities;

public class MainGraphique {

    public static void main(String[] args) {

        boolean demo = args.length > 0 && "-demo".equals(args[0]);

        SwingUtilities.invokeLater(
        //lance la création de la fenêtre au bon moment, sur le fil d'exécution réservé à l'interface graphique
                () -> new FenetreJeu(demo)
                //()-> signifie : « exécute l'instruction qui suit »
        );
    }
}
