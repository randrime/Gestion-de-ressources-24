package main.Vue;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import javax.imageio.ImageIO;
import java.awt.*;

import main.Modele.Carte;
import main.Modele.CaseRessource;
import ressource.*;


public class ViewRessource {
    private HashMap <String, Image> images = new HashMap<String, Image>(); 
    private int cellSize ; 

    public ViewRessource(int cellSize){
        this.cellSize =cellSize ; 
        loadImages(); 
    }
    
    private void loadImages() {
        try {
            images.put("fraise", ImageIO.read(new File("fraise.png"))); 
            images.put("pomme", ImageIO.read(new File("pomme.png"))); 
            images.put("banane", ImageIO.read(new File("banane.png"))); 
            images.put("ananas", ImageIO.read(new File("ananas.png"))); 
            images.put("pasteque", ImageIO.read(new File("pasteque.png"))); 
        } catch(IOException e) {
            System.err.println("Error loading images: " + e.getMessage());
            e.printStackTrace();
        }
    }
    

    public void drawRessources(Graphics g, Carte carte, int startX, int startY) {
        for (int i = 0; i < carte.getLargeur(); i++) { // Parcourir la largeur de la carte
            for (int j = 0; j < carte.getLongueur(); j++) { // Parcourir la longueur de la carte
                if (carte.getCases()[i][j] instanceof CaseRessource) {
                    CaseRessource caseRessource = (CaseRessource) carte.getCases()[i][j];
                    String nomRessource = caseRessource.getRessource().getNom();
                    Image img = images.get(nomRessource);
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

