package main.Vue;

import javax.swing.*;
import java.awt.*;

public class ViewJeu {
    private static JFrame gameFrame = new JFrame("Titre du jeu");
    private static Dimension dimension = java.awt.Toolkit.getDefaultToolkit().getScreenSize() ;
    private static MenuPrincipal vmp = new MenuPrincipal() ;
   

    public static void afficheJeu(){
        // POUR L AFFICHAGE DE LA FENETRE
        // Pour dire que lorsque qu'on clique sur la croix de la fenêtre, on ferme la fenêtre
        gameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE) ;
        // Pour mettre la taille de la fenêtre au dimension de l'écran de jeu mais on peut la changer si besoin
        gameFrame.setSize(dimension);

        // POUR L AFFICHAGE DU MENU
        // Pour centrer les éléments de MenuPrincipal verticalement
        gameFrame.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        // On ajoute le MenuPrincipal
        gameFrame.add(vmp.showMP(), gbc);

        gameFrame.setVisible(true);
    }

   
}
