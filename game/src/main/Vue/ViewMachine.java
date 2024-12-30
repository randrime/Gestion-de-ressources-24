package main.Vue;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;
import javax.imageio.ImageIO;

import main.Modele.Machine;

public class ViewMachine {
    private HashMap<String, BufferedImage> images; // Stocke les images par machine

    public ViewMachine(){
        images = new HashMap<>();
        loadImages(); // Charger les images lors de l'initialisation
    }

    private void loadImages() {
        // Base path relatif au classpath
        String basePath = "/ressource/";
        try {
            images.put("jamfactory", ImageIO.read(getClass().getResourceAsStream(basePath + "jamfactory.png")));
        } catch (IOException | NullPointerException e) {
            System.err.println("Erreur lors du chargement des images : " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void drawMachine(Graphics g, Machine m, int cellSize, int startX, int startY){
        System.out.println("ça arrive");
    }

}
