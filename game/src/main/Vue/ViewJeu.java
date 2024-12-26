package main.Vue;

import javax.swing.*;
import java.awt.*;
import main.Modele.*;

public class ViewJeu{
    protected static JFrame gameFrame = new JFrame("Titre du jeu");
    private static Dimension dimension = java.awt.Toolkit.getDefaultToolkit().getScreenSize() ;
    private static Carte carte = new Carte(15,29) ; //J'ai mis en fonction de la taille de mon écran, mais modif a venir pour s'adapter à tous les écrans si j'y arrive
    private ViewJeuPanel jeuPanel;
    private static MenuPrincipal vmp ; 


    public ViewJeu() {
        this.jeuPanel = new ViewJeuPanel(carte); // Affichage de l'écran de Jeu
        this.vmp = new MenuPrincipal(this); 
    }

    // --------------------------- MÉTHODE POUR AFFICHER LE JEU ----------------------------

    public void afficheJeu() {
        // POUR L AFFICHAGE DE LA FENETRE
        // Pour dire que lorsque qu'on clique sur la croix de la fenêtre, on ferme la fenêtre
        gameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Pour mettre la taille de la fenêtre au dimension de l'écran de jeu mais on peut la changer si besoin
        gameFrame.setSize(dimension);
    
        // Initialiser le panneau de jeu (mais ne pas l'afficher encore)
        jeuPanel = new ViewJeuPanel(carte);
        
        // Afficher le menu principal
        afficherMenuPrincipal();
    
        gameFrame.setLocationRelativeTo(null);
        gameFrame.setVisible(true); // Rendre la fenêtre visible
    }
    
    // ---------------------------- MÉTHODE POUR L AFFICHAGE DU MENU  -----------------------------

    private void afficherMenuPrincipal() {
        // Supprimer tous les composants actuels de la fenêtre
        gameFrame.getContentPane().removeAll();
        // Pour centrer les éléments de MenuPrincipal verticalement
        gameFrame.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gameFrame.add(vmp.showMP(), gbc);
        // Mettre à jour et redessiner la fenêtre
        gameFrame.revalidate();
        gameFrame.repaint();
    }

    // ------------------------- MÉTHODE POUR INITIALISER LE JEU -------------------------------

    public void startGame() {
        // supprimer tous les composants actuels de la fenêtre -> ici le menu principal
        gameFrame.getContentPane().removeAll();
        gameFrame.setLayout(new BorderLayout());
         // ajouter la carte de jeu au centre de la fenêtre
        gameFrame.add(jeuPanel, BorderLayout.CENTER);
         // mettre à jour et redessiner la fenêtre
        gameFrame.revalidate();
        gameFrame.repaint();
         // pour que le clavier fonctionne
        jeuPanel.requestFocusInWindow();
         // appel de la fonction dans ViewJeuPanel pour démarrer la logique du jeu 
        jeuPanel.startGameThread();
        // System.out.println("Jeu démarré"); // pour vérifier si le jeu est démarrer
    }
    
}


