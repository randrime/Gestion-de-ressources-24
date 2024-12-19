package main.Vue;

import javax.swing.*;
import java.awt.*;
import main.*;

public class ViewJeu extends Jeu{
    protected static JFrame gameFrame = new JFrame("Titre du jeu");
    private static Dimension dimension = java.awt.Toolkit.getDefaultToolkit().getScreenSize() ;

    public static void afficheJeu(){
        // POUR L AFFICHAGE DE LA FENETRE
        // Pour dire que lorsque qu'on clique sur la croix de la fenêtre, on ferme la fenêtre
        gameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE) ;
        // Pour mettre la taille de la fenêtre au dimension de l'écran de jeu mais on peut la changer si besoin
        gameFrame.setSize(dimension);

        // On ajoute/affiche la carte
        ViewCarte.showMap(carte);
        gameFrame.setVisible(true);
    }
}
