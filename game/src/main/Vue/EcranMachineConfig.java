package main.Vue;

import java.awt.*;
import javax.swing.*;
import main.Modele.*;

public class EcranMachineConfig extends JFrame {
    private Machine machine; 
    private Recette recette; 
    private Ressource[] ressourceDispo ;

    public EcranMachineConfig(Machine machine, Ressource[] ressourceDispo) {
        this.machine = machine; 
        this.recette = new Recette(); // Initialiser les recettes disponibles
        this.ressourceDispo = ressourceDispo ;

        setTitle("Configuration de la machine");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(0, 1)); 

        Ressource[] sansDoublons = sansDoublons(ressourceDispo) ;
        if (machine instanceof Machine.Recolteuse) {

            // Pour DROPCOLLECTOR :
            if (machine instanceof DropCollector) {
                add(new JLabel("Choisissez la ressource à récolter :"));
                for (int i = 0; i < sansDoublons.length; i++) {
                    if (sansDoublons[i] instanceof Pomme || sansDoublons[i] instanceof Banane) {
                        JButton ressourceDispButton = new JButton(sansDoublons[i].getNom()) ;
                        // TODO : le temps pour ajouter une ressource dans stock
                        // ressourceDispButton.addActionListener(null);
                        add(ressourceDispButton) ;
                    }
                }
            
                //Bouton annuler:
                JButton cancelButton = new JButton("Annuler");
                cancelButton.addActionListener(e -> dispose());
                add(cancelButton);

                setVisible(true); 
        
            } 

            // Pour FRUITPICKER :
            else if (machine instanceof FruitPicker) {
                add(new JLabel("Choisissez la ressource à récolter :"));
                for (int i = 0; i < sansDoublons.length; i++) {
                    if (sansDoublons[i] instanceof Fraise || sansDoublons[i] instanceof Ananas || sansDoublons[i] instanceof Pasteque) {
                        JButton ressourceDispButton = new JButton(sansDoublons[i].getNom()) ;
                        // TODO : le temps pour ajouter une ressource dans stock
                        // ressourceDispButton.addActionListener(null);
                        add(ressourceDispButton) ;
                    }
                }

                //Bouton annuler: 
                JButton cancelButton = new JButton("Annuler");
                cancelButton.addActionListener(e -> dispose());
                add(cancelButton);
                
                setVisible(true); 
            }
        
        
    }
    // Pour les USINES :
    if (machine instanceof Machine.Usine) {
        add(new JLabel("Choisissez la recette à utiliser :"));
        
        for (String key : recette.getRecetteKeys()) {
            RecetteRessource recetteRessource = recette.getRecetteMenu(key.split("\\+")[0], key.split("\\+")[1]);
            if (recetteRessource != null) {
                JButton recetteButton = new JButton(recetteRessource.getNom());
                recetteButton.addActionListener(e -> {
                    ((Machine.Usine) machine).setRecette(recetteRessource); // Définir la recette pour l'usine
                    ((Machine.Usine) machine).addToInventory(recetteRessource); // Ajouter la recette à l'inventaire
                    dispose(); 
                });
                add(recetteButton); // Ajouter le bouton pour chaque recette disponible
            }
        }

        //Bouton annuler: 
        JButton cancelButton = new JButton("Annuler");
        cancelButton.addActionListener(e -> dispose());
        add(cancelButton);
         
        setVisible(true); 
         
        }

    }

    // ----------------------------------------------- MÉTHODES POUR MANIPULER LES TABLEAUX -------------------------
    private Ressource[] sansDoublons(Ressource[] ressourceDispo){
        Ressource[] ans = new Ressource[8] ;

        for (int i = 0; i < ressourceDispo.length; i++) {
            if (ressourceDispo[i]!=null&&!isEgal(ans, ressourceDispo[i].getNom())) {
                ans[i] = ressourceDispo[i] ;
            }
        }

        return sansCaseNull(ans) ;
    }

    private boolean isEgal(Ressource[] ans, String s){
        for (int i = 0; i < ans.length; i++) {
            if (ans[i]!=null&&ans[i].getNom().equals(s)) {
                return true ;
            }
        }
        return false ;
    }

    private Ressource[] sansCaseNull(Ressource[] ans){
        int taille = 0 ;
        for (int i = 0; i < ans.length; i++) {
            if (ans[i]!=null) {
                taille ++ ;
            }
        }

        Ressource[] answer = new Ressource[taille] ;
        taille = 0 ;
        for (int i = 0; i < ans.length; i++) {
            if (ans[i]!=null) {
                answer[taille] = ans[i] ;
                taille ++ ;
            }
        }
        return answer ;
    }

}


