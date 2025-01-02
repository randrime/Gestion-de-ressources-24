package main.Vue;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;
import javax.imageio.ImageIO;
import javax.swing.JButton;

import main.Modele.Carte;
import main.Modele.CocktailMaker;
import main.Modele.JamFactory;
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
            images.put("JamFactory", ImageIO.read(getClass().getResourceAsStream(basePath + "jamfactory.png")));
            images.put("CocktailMaker", ImageIO.read(getClass().getResourceAsStream(basePath + "CocktailMaker.png")));
            images.put("DropCollector", ImageIO.read(getClass().getResourceAsStream(basePath + "DropCollector.png")));
            images.put("FruitMixer", ImageIO.read(getClass().getResourceAsStream(basePath + "FruitMixer.png")));
            images.put("FruitPicker", ImageIO.read(getClass().getResourceAsStream(basePath + "FruitPicker.png")));

        } catch (IOException | NullPointerException e) {
            System.err.println("Erreur lors du chargement des images : " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void drawMachine(Graphics g, Machine m, int cellSize, int startX, int startY){
        
    }

    public void draw(Graphics g, Machine machine, JButton panel) {
        String machineClassName = machine.getClass().getSimpleName();
        BufferedImage machineImage = images.get(machineClassName);
        if (machineImage != null) {
            g.drawImage(machineImage, 0, 0, panel.getWidth(), panel.getHeight(), null);
        } else {
            System.err.println("Image non trouvée pour la machine : " + machineClassName);
        }
    }

    public void drawMachine(Graphics g, Carte carte, int cellSize, int startX, int startY) {
       for (int i = 0; i < carte.getLargeur(); i++) { // Parcourir la largeur de la carte
            for (int j = 0; j < carte.getLongueur(); j++) { // Parcourir la longueur de la carte
                if (carte.getCases()[i][j].getTypeCase() instanceof Machine) {
                    String machineClassName = carte.getCases()[i][j].getTypeCase().getClass().getSimpleName();
                    BufferedImage machineImage = images.get(machineClassName);
                    if (machineImage != null) {
                        g.drawImage(machineImage,  startX + j * cellSize, 
                        startY + i * cellSize, 
                        cellSize, cellSize, null);
                    } else {
                        System.err.println("Image non trouvée pour la machine : " + machineClassName);
                    }
                } 
            }
        }
    }

}
