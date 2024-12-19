package main.Vue;

import main.Modele.Carte;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;

public class ViewCarte extends ViewJeu{
    
    public static void showMap(Carte c){
        // JPanel panel = new JPanel() ;
        // panel.setLayout(new GridLayout(c.getLargeur(),c.getLongueur()));
        // Je mets le layout en grid à la taille du tableau de case de la carte
        gameFrame.setLayout(new GridLayout(c.getLargeur(),c.getLongueur()));
        // Pour que les cases restent carrés peu importe la taille de la fenêtre
        // gameFrame.addComponentListener(new ComponentAdapter() {
        //     @Override
        //     public void componentResized(Component c){
        //         int size = Math.min(gameFrame.getContentPane().getWidth() / cols, 
        //                             gameFrame.getContentPane().getHeight() / rows);
        //         gridPanel.setPreferredSize(new Dimension(size * cols, size * rows));
        //         gameFrame.pack();
        //     }
        // });
        // Pour chaque case du tableau je crée un nouveau ViewCase (qui possède la couleur de la case)
        for (int i = 0; i < c.getLargeur(); i++) {
            for (int j = 0; j < c.getLongueur(); j++) {
                ViewCase vc = new ViewCase(c.getCases()[i][j].getType()) ;
                //j'ajoute le panel qui a été crée par vc au gameframe
                gameFrame.add(vc.getCell()) ;
            }
        }

    }



}
