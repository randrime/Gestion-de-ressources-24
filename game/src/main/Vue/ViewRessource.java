package main.Vue;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;
import javax.imageio.ImageIO;
import javax.swing.JPanel;
import main.Modele.Carte;
import main.Modele.Ressource;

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
            images.put("fraise", ImageIO.read(getClass().getResourceAsStream(basePath + "fraise.png")));
            images.put("pomme", ImageIO.read(getClass().getResourceAsStream(basePath + "pomme.png")));
            images.put("banane", ImageIO.read(getClass().getResourceAsStream(basePath + "banane.png")));
            images.put("ananas", ImageIO.read(getClass().getResourceAsStream(basePath + "ananas.png")));
            images.put("pasteque", ImageIO.read(getClass().getResourceAsStream(basePath + "pasteque.png")));
            images.put("basteque", ImageIO.read(getClass().getResourceAsStream(basePath + "basteque.png")));
            images.put("fraisane", ImageIO.read(getClass().getResourceAsStream(basePath + "fraisane.png")));
            images.put("fraisteque", ImageIO.read(getClass().getResourceAsStream(basePath + "fraisteque.png")));
            images.put("franas", ImageIO.read(getClass().getResourceAsStream(basePath + "franas.png")));
            images.put("pasnanas", ImageIO.read(getClass().getResourceAsStream(basePath + "pasnanas.png")));
            images.put("paspomme", ImageIO.read(getClass().getResourceAsStream(basePath + "paspomme.png")));
            images.put("pomane", ImageIO.read(getClass().getResourceAsStream(basePath + "pomane.png")));
            images.put("sweetcocktail", ImageIO.read(getClass().getResourceAsStream(basePath + "sweetcocktail.png")));
            images.put("suspiciouscocktail", ImageIO.read(getClass().getResourceAsStream(basePath + "suspiciouscocktail.png")));
            images.put("spicycocktail", ImageIO.read(getClass().getResourceAsStream(basePath + "spicycocktail.png")));
            images.put("confituremagique", ImageIO.read(getClass().getResourceAsStream(basePath + "confituremagique.png")));
            images.put("saladefruits", ImageIO.read(getClass().getResourceAsStream(basePath + "saladefruits.png")));
            images.put("jusfruits", ImageIO.read(getClass().getResourceAsStream(basePath + "jusfruits.png")));
            images.put("smoothie", ImageIO.read(getClass().getResourceAsStream(basePath + "smoothie.png")));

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
                    String nomRessource = carte.getCases()[i][j].getTypeCase().getClass().getSimpleName().toLowerCase();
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
        if (temp != null) {
            String ressourceClassName = temp.getNom();
            BufferedImage ressourceImage = images.get(ressourceClassName);
            if (ressourceImage != null) {
                g.drawImage(ressourceImage, 0, 0, panel.getWidth(), panel.getHeight(), null);
            } else {
                System.out.println(ressourceClassName);
            }
        } 
    }

    public void drawRessources(Graphics g, String temp, JPanel panel) {
        if (images.containsKey(temp)) { 
            BufferedImage ressourceImage = images.get(temp); 
            if (ressourceImage != null) {
                g.drawImage(ressourceImage, 0, 0, panel.getWidth(), panel.getHeight(), null);
            } else {
                System.out.println("Image introuvable pour : " + temp);
            }
        } else {
            System.out.println("Clé non trouvée dans la HashMap : " + temp);
        }
    }
    
}
