package main.Vue; 

import javax.swing.*;
import java.awt.*;

import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

import main.*;
import main.Modele.Carte;


public class ViewJeu{
    private JFrame gameFrame = new JFrame("Titre du jeu");
    private Dimension dimension = java.awt.Toolkit.getDefaultToolkit().getScreenSize() ;
    private Carte carte = new Carte(15,28) ; //J'ai mis en fonction de la taille de mon écran, mais modif a venir pour s'adapter à tous les écrans si j'y arrive
    private ViewCarte vcarte;
    private ViewJoueur vjoueur ; 
    private Jeu jeu;

    public ViewJeu() {
        this.vcarte = new ViewCarte(carte);
        this.vjoueur = new ViewJoueur();
        this.jeu = new Jeu(vcarte, vjoueur);
        vjoueur.setCellSize(vcarte.getCellSize());
    }

    public void afficheJeu(){
        // POUR L AFFICHAGE DE LA FENETRE
        // Pour dire que lorsque qu'on clique sur la croix de la fenêtre, on ferme la fenêtre
        gameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE) ;

        // Pour mettre la taille de la fenêtre au dimension de l'écran de jeu mais on peut la changer si besoin
        gameFrame.setSize(dimension);
        gameFrame.add(vcarte);
        gameFrame.add(vjoueur);
        gameFrame.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e){
                vcarte.repaint();
                vjoueur.repaint();
            }
        });
        

        //Pour centrer la map
        gameFrame.setLocationRelativeTo(null);
        gameFrame.setVisible(true);

        
        jeu.startGameThread();
        
    }
}
