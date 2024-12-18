package main ;

import javax.swing.*;

import main.Modele.*;

public class Jeu {
    private Carte carte ;
    private Joueur joueur ;
    // private MenuPrincipal mp ;


    public static void main(String[] args) {
        JFrame frame = new JFrame("Fenêtre avec Bouton");
        JButton button = new JButton("Cliquez-moi");

        frame.setSize(400, 200); // Fixer une taille pour la fenêtre
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(button); // Ajouter le bouton à la fenêtre
        frame.setVisible(true); // Afficher la fenêtre
    }
}


