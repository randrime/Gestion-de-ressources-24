package main.Vue;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;

import javax.imageio.ImageIO;

public class ViewMarche {
    private HashMap<String, BufferedImage> marche; // Stocke les images par ressource

    public ViewMarche() {
        this.marche = new HashMap<>();
        loadImages(); // Charger les images lors de l'initialisation
    }

    private void loadImages() {
        // Base path relatif au classpath
        String basePath = "/ressource/";
        try {
            marche.put("marche", ImageIO.read(getClass().getResourceAsStream(basePath + "marche.png")));
        } catch (IOException | NullPointerException e) {
            System.err.println("Erreur lors du chargement des images : " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void drawMarche(Graphics g, int cellSize, int x, int y) {
        BufferedImage img = marche.get("marche");
        if (marche != null) {
            g.drawImage(img, x, y, cellSize, cellSize, null);
        } else {
            g.setColor(Color.BLUE);
            g.fillRect(x, y, cellSize, cellSize);
        }
    }
}

