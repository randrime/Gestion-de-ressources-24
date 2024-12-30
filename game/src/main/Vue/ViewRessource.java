package main.Vue;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;

import main.Modele.Carte;
import main.Modele.CaseRessource;


public class ViewRessource {
    private HashMap <String, BufferedImage> images = new HashMap<String, BufferedImage>(); 
    private int cellSize ; 

    public ViewRessource(int cellSize){
        this.cellSize =cellSize ; 
        loadImages(); 
    }
    
    private void loadImages() {
        String basePath = "ressources/fruits/"; // Chemin vers le dossier contenant les images
        try {
            images.put("fraise", ImageIO.read(new File(basePath+"fraise.png"))); 
            images.put("pomme", ImageIO.read(new File(basePath+"pomme.png"))); 
            images.put("banane", ImageIO.read(new File(basePath+"banane.png"))); 
            images.put("ananas", ImageIO.read(new File(basePath+"ananas.png"))); 
            images.put("pasteque", ImageIO.read(new File(basePath+"pasteque.png"))); 
        } catch(IOException e) {
            System.err.println("Error loading images: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public Color getColorForResource(String nomRessource) {
        switch (nomRessource) {
            case "fraise": return Color.PINK;
            case "pomme": return Color.RED;
            case "banane": return Color.YELLOW;
            case "ananas": return Color.ORANGE;
            case "pasteque": return Color.MAGENTA;
            default: return Color.GRAY; // Couleur par défaut si la ressource est inconnue
        }
    }
    
    

    public void drawRessources(Graphics g, Carte carte, int startX, int startY) {
       
        for (int i = 0; i < carte.getLargeur(); i++) { // Parcourir la largeur de la carte
            for (int j = 0; j < carte.getLongueur(); j++) { // Parcourir la longueur de la carte
                if (carte.getCases()[i][j] instanceof CaseRessource) {
                    CaseRessource caseRessource = (CaseRessource) carte.getCases()[i][j];
                    String nomRessource = caseRessource.getRessource().getNom();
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
}

