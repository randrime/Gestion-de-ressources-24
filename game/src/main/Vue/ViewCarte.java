package main.Vue;

import main.Modele.Carte;

import javax.swing.*;
import java.awt.*;

// Je vais fractionner le code en ViewCase, là je suis juste heureuse d'avoir pu faire ce que je voulais
public class ViewCarte extends JPanel{
    private Carte carte ;
    private int cellSize ;

    public ViewCarte(Carte c){
        this.carte = c ;
        setLayout(null);
    }

    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        //taille du gameFrame
        int width = getWidth() ;
        int height = getHeight() ;
        // taille du tableau 2D Carte
        int rows = carte.getLargeur() ;
        int cols = carte.getLongueur() ;

        //taille de la cellule en fonction de la taille de l'écran (le ratio)
        cellSize = Math.min(width/cols, height/rows) ;

        //pour démarrer l'affichage en haut à gauche et pas au milieu de l'écran
        int startX = (width - (cellSize * cols)) / 2;
        int startY = (height - (cellSize * rows)) / 2;

        //pour chaque case du tableau, on affiche un carré de couleur de taille cellSize
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int x = startX + j * cellSize;
                int y = startY + i * cellSize;

                if (carte.getCases()[i][j].getType()==1) {
                    g.setColor(new Color(119, 221, 119));
                } else {
                    g.setColor(new Color(210, 180, 140));
                }

                g.fillRect(x, y, cellSize, cellSize);
                g.setColor(new Color(200, 238, 144));
                g.drawRect(x, y, cellSize, cellSize);
            }
        }
        
        drawJoueur(g);
        
    }

    public void drawJoueur(Graphics g){
        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(Color.BLACK);
        g2.fillRect(0, 52, cellSize, cellSize);}

    //Getters
    public int getCellSize(){return this.cellSize; }
    public Carte getCarte() {return this.carte; }
    
    
    

}

