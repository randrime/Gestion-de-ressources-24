package main ;

import java.awt.Dimension;
import javax.swing.*;

import main.Modele.*;

public class Jeu {
    private static JFrame gameFrame = new JFrame("Titre du jeu") ;
    private static Dimension dimension = java.awt.Toolkit.getDefaultToolkit().getScreenSize() ;
    private Carte carte ;
    private Joueur joueur ;
    // private MenuPrincipal mp ;

    public static void main(String[] args) throws Exception {
        gameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE) ;
        gameFrame.setSize(dimension);
        gameFrame.setVisible(true);
    }
}


