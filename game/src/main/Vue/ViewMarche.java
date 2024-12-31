package main.Vue;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

/*public class ViewMarche {
    private BufferedImage marche ; //image du marche
    
    public ViewMarche() {
        this.marche = new BufferedImage(0, 0, 0); 
        load(); 
    }

    private void load(){
        try {
            this.marche = ImageIO.read(getClass().getResourceAsStream("/ressource/marche.png"));
        } catch (IOException e) {
            System.err.println("Erreur : Impossible de charger l'image du marché.");
            e.printStackTrace();
        }
    }

     public void drawMarche(Graphics g, int cellSize, int x, int y) {
        if (marche != null) {
            Image image = marche.getScaledInstance(cellSize, cellSize, Image.SCALE_SMOOTH);
            g.drawImage(image, x, y, null);
        } else {
            g.setColor(Color.BLUE);
            g.fillRect(x, y, cellSize, cellSize);
        }
    }
    
}*/


