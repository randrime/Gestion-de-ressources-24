package main.Vue;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;
import javax.imageio.ImageIO;
import javax.swing.JPanel;

import main.Modele.Carte;
import main.Modele.Ressource;
import main.Modele.RessourceDeBase;

public class ViewRessource {
    private HashMap<String, BufferedImage> images; // Stocke les images par ressource

    public ViewRessource() {
        images = new HashMap<>();
        loadImages(); // Charger les images lors de l'initialisation
    }

    private void loadImages() {
        // Base path relatif au classpath
        String basePath = "/ressource/";
        try {
            images.put("Fraise", ImageIO.read(getClass().getResourceAsStream(basePath + "fraise.png")));
            images.put("Pomme", ImageIO.read(getClass().getResourceAsStream(basePath + "pomme.png")));
            images.put("Banane", ImageIO.read(getClass().getResourceAsStream(basePath + "banane.png")));
            images.put("Ananas", ImageIO.read(getClass().getResourceAsStream(basePath + "ananas.png")));
            images.put("Pasteque", ImageIO.read(getClass().getResourceAsStream(basePath + "pasteque.png")));
        } catch (IOException | NullPointerException e) {
            System.err.println("Erreur lors du chargement des images : " + e.getMessage());
            e.printStackTrace();
        }
    }

    public Color getColorForResource(String nomRessource) {
        switch (nomRessource) {
            case "fraise":
                return Color.PINK;
            case "pomme":
                return Color.RED;
            case "banane":
                return Color.YELLOW;
            case "ananas":
                return Color.ORANGE;
            case "pasteque":
                return Color.MAGENTA;
            default:
                return Color.GRAY; // Couleur par défaut si la ressource est inconnue
        }
    }

    public void drawRessources(Graphics g, Carte carte, int cellSize, int startX, int startY) {
        for (int i = 0; i < carte.getLargeur(); i++) { // Parcourir la largeur de la carte
            for (int j = 0; j < carte.getLongueur(); j++) { // Parcourir la longueur de la carte
                if (carte.getCases()[i][j].getTypeCase() instanceof Ressource) {
                    // Ressource caseRessource = (Ressource) carte.getCases()[i][j].getTypeCase();
                    String nomRessource = carte.getCases()[i][j].getTypeCase().getClass().getSimpleName();
                    BufferedImage img = images.get(nomRessource);
                    if (img != null) {
                        g.drawImage(img, 
                                    startX + j * cellSize, 
                                    startY + i * cellSize, 
                                    cellSize, cellSize, null);
                    } else {
                        System.out.println("Image non trouvée pour : " + nomRessource);
                    }
                }
            }
        }
    }

    public void drawRessources(Graphics g, Ressource temp, JPanel panel) {
        if (temp instanceof RessourceDeBase) {
            String ressourceClassName = temp.getClass().getSimpleName();
            BufferedImage ressourceImage = images.get(ressourceClassName);
            if (ressourceImage != null) {
                g.drawImage(ressourceImage, 0, 0, panel.getWidth(), panel.getHeight(), null);
            } else {
                System.err.println("Image non trouvée pour la ressource : " + ressourceClassName);
            }
        } else {
            // TODO : image des RecetteRessource
            System.out.println("pas encore d'image");
        }
        
    }
}
