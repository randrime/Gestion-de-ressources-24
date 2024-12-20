package main.Vue;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

import main.Modele.Carte;

public class ViewJeu {
    private JFrame gameFrame = new JFrame("Titre du jeu");
    private Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
    private Carte carte = new Carte(15, 28); // Initialiation de la carte 
    private ViewJeuPanel jeuPanel;

    public ViewJeu() {
        this.jeuPanel = new ViewJeuPanel(carte); // Affichage de l'écran de Jeu
    }

    public void afficheJeu() {
        // POUR L AFFICHAGE DE LA FENETRE
        // Pour dire que lorsque qu'on clique sur la croix de la fenêtre, on ferme la fenêtre
        gameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Pour mettre la taille de la fenêtre au dimension de l'écran de jeu mais on peut la changer si besoin
        gameFrame.setSize(dimension);
        //Ajour de l'écran de jeu dans la frame
        gameFrame.add(jeuPanel);
        gameFrame.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                jeuPanel.repaint();
            }
        });

        gameFrame.setLocationRelativeTo(null);
        gameFrame.setVisible(true);

        jeuPanel.startGameThread(); //Run du jeu
    }
}


