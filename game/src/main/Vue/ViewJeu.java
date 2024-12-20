package main.Vue;

import javax.swing.*;
import java.awt.*;
<<<<<<< HEAD

public class ViewJeu {
    private static JFrame gameFrame = new JFrame("Titre du jeu");
    private static Dimension dimension = java.awt.Toolkit.getDefaultToolkit().getScreenSize() ;
    private static MenuPrincipal vmp = new MenuPrincipal() ;
=======
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

import main.*;
import main.Modele.Carte;

public class ViewJeu extends Jeu{
    protected static JFrame gameFrame = new JFrame("Titre du jeu");
    private static Dimension dimension = java.awt.Toolkit.getDefaultToolkit().getScreenSize() ;
    private static Carte carte = new Carte(15,28) ; //J'ai mis en fonction de la taille de mon écran, mais modif a venir pour s'adapter à tous les écrans si j'y arrive
    protected static ViewCarte vcarte = new ViewCarte(carte);
>>>>>>> 8c524124ef601bbb66fa185cbea997891ce614e8

    public static void afficheJeu(){
        // POUR L AFFICHAGE DE LA FENETRE
        // Pour dire que lorsque qu'on clique sur la croix de la fenêtre, on ferme la fenêtre
        gameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE) ;
<<<<<<< HEAD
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

=======

        // Pour mettre la taille de la fenêtre au dimension de l'écran de jeu mais on peut la changer si besoin
        gameFrame.setSize(dimension);

        // On ajoute/affiche la carte
        gameFrame.add(vcarte);
        gameFrame.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e){
                vcarte.repaint();
            }
        });

        //Pour centrer la map
        gameFrame.setLocationRelativeTo(null);
>>>>>>> 8c524124ef601bbb66fa185cbea997891ce614e8
        gameFrame.setVisible(true);
    }
}
