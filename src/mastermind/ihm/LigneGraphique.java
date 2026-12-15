/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package mastermind.ihm;

import javax.swing.*;
import java.awt.GridLayout;
import mastermind.modele.*;

public class LigneGraphique extends JPanel {

    private final PionGraphique[] pions = new PionGraphique[4];
    private final JLabel bp = new JLabel("-", SwingConstants.CENTER);
    private final JLabel mp = new JLabel("-", SwingConstants.CENTER);

    public LigneGraphique(int numero) {
        setLayout(new GridLayout(1, 7, 4, 0));

        add(new JLabel(String.valueOf(numero), SwingConstants.CENTER));

        for (int i = 0; i < pions.length; i++) {
            pions[i] = new PionGraphique();
            add(pions[i]);
        }

        add(bp);
        add(mp);
    }

    public void afficher(Essaie essai) {
        for (int i = 0; i < pions.length; i++) {
            String code = essai == null ? "" :
                essai.getProposition().couleurA(i);
            pions[i].afficher(code);
        }

        bp.setText(essai == null ? "-" :
            String.valueOf(essai.getResultat().getBienPlaces()));

        mp.setText(essai == null ? "-" :
            String.valueOf(essai.getResultat().getMalPlaces()));
    }
    
    
    
public static void main(String[] args) {

    // 1. Créer une partie avec le secret RBRV
    Partie partie = new Partie(new Combinaison("RBRV"));

    // 2. Proposer JJOO
    partie.proposer("JJOO");

    // 3. Créer deux lignes graphiques
    LigneGraphique ligne1 = new LigneGraphique(1);
    LigneGraphique ligne2 = new LigneGraphique(2);

    // 4. Afficher le premier essai
    ligne1.afficher(partie.getEssai(0));

    // 5. Afficher une ligne vide
    ligne2.afficher(null);

    // 6. Mettre les deux lignes dans un panneau
    JPanel panneau = new JPanel(new GridLayout(2, 1, 0, 5));
    panneau.add(ligne1);
    panneau.add(ligne2);

    // 7. Afficher le panneau
    JOptionPane.showMessageDialog(null, panneau);
    }

}

