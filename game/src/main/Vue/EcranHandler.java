package main.Vue;

import javax.swing.*;

import main.GamePanel;

import java.awt.*;

public class EcranHandler{
    protected static JFrame gameFrame = new JFrame("Titre du jeu");
    private Dimension dimension = java.awt.Toolkit.getDefaultToolkit().getScreenSize() ;
    private GamePanel jeuPanel;
    private NavBar navBar ;
    private static MenuPrincipal mp ; 


    public EcranHandler() {
        mp = new MenuPrincipal(this);
        this.jeuPanel = new GamePanel(dimension); // Affichage de l'écran de Jeu
        this.navBar = new NavBar(mp,jeuPanel) ;
    }

    // --------------------------- MÉTHODE POUR AFFICHER LE JEU ----------------------------

    public void afficheJeu() {
        // POUR L AFFICHAGE DE LA FENETRE
        // Pour dire que lorsque qu'on clique sur la croix de la fenêtre, on ferme la fenêtre
        gameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Pour mettre la taille de la fenêtre au dimension de l'écran de jeu mais on peut la changer si besoin
        gameFrame.setSize(dimension);
        
        // Afficher le menu principal
        afficherMenuPrincipal();
    
        gameFrame.setLocationRelativeTo(null);
        gameFrame.setVisible(true); // Rendre la fenêtre visible
    }
    
    // ---------------------------- MÉTHODE POUR L AFFICHAGE DU MENU  -----------------------------

    private void afficherMenuPrincipal() {
        // Faire apparaître le MenuPrincipal
        mp.setVisible(true);
        // Pour centrer les éléments de MenuPrincipal verticalement
        gameFrame.setLayout(new GridBagLayout());
        gameFrame.add(mp);
        // Mettre à jour et redessiner la fenêtre
        gameFrame.revalidate();
        gameFrame.repaint();
    }

    // ------------------------- MÉTHODE POUR INITIALISER LE JEU -------------------------------

    public void startGame() {
        // là ça démarre la dernière partie qu'on a lancé
        jeuPanel.setVisible(true);
        navBar.setVisible(true);
        gameFrame.setLayout(new BorderLayout());
         // ajouter la carte de jeu au centre de la fenêtre + la navBar
        gameFrame.add(jeuPanel, BorderLayout.CENTER);
        gameFrame.add(navBar, BorderLayout.WEST) ;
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


