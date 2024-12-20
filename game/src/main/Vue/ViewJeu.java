package main.Vue;

import javax.swing.*;
import java.awt.*;
import main.Modele.*;

import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class ViewJeu{
    protected static JFrame gameFrame = new JFrame("Titre du jeu");
    private static Dimension dimension = java.awt.Toolkit.getDefaultToolkit().getScreenSize() ;
    private static Carte carte = new Carte(15,28) ; //J'ai mis en fonction de la taille de mon écran, mais modif a venir pour s'adapter à tous les écrans si j'y arrive
    private ViewJeuPanel jeuPanel;
    private static MenuPrincipal vmp = new MenuPrincipal() ;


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

        // POUR L AFFICHAGE DU MENU
        // Pour centrer les éléments de MenuPrincipal verticalement
        gameFrame.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        // On ajoute le MenuPrincipal
        gameFrame.add(vmp.showMP(), gbc);

        gameFrame.setLocationRelativeTo(null);
        gameFrame.setVisible(true);

        jeuPanel.startGameThread(); //Run du jeu
    }
}


