package main.Vue;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.Modele.Joueur;

public class ViewJoueur {
    private Joueur joueur ;
    private BufferedImage joueurImage; // L'image du joueur

    public ViewJoueur(Joueur joueur) {
        this.joueur = joueur ;
        try {
            this.joueurImage = ImageIO.read(getClass().getResourceAsStream("/ressource/player.jpg"));
        } catch (IOException e) {
            System.err.println("Erreur : Impossible de charger l'image du joueur.");
            e.printStackTrace();
        }
    }

    public void draw(Graphics g, int cellSize, int startX, int startY) {
        if (joueurImage != null) {
            // Redimensionner l'image pour correspondre à la taille de la cellule
            Image scaledImage = joueurImage.getScaledInstance(cellSize, cellSize, Image.SCALE_SMOOTH);
            // Dessiner l'image à la position du joueur
            g.drawImage(scaledImage, startX + joueur.getJoueurX() * cellSize, startY + joueur.getJoueurY() * cellSize, null);
        } else {
            // Si l'image n'est pas chargée, dessiner un carré noir par défaut
            g.setColor(Color.BLACK);
            g.fillRect(startX + joueur.getJoueurX() * cellSize, startY + joueur.getJoueurY() * cellSize, cellSize, cellSize);
        }
    }

    
}
