package main.Vue;

import java.awt.*;
import javax.swing.*;
import main.GamePanel;
import main.Modele.*;

public class EcranMachineConfig extends JFrame {
    private Machine machine; 
    private Recette recette; 
    private Ressource[] ressourceDispo ;
    private GamePanel gamePanel ;

    public EcranMachineConfig(GamePanel gamePanel, Machine machine, Ressource[] ressourceDispo) {
        this.gamePanel = gamePanel ;
        this.machine = machine; 
        this.ressourceDispo = ressourceDispo;
        if (machine instanceof Machine.Usine) {
            this.recette = new Recette( (Machine.Usine) machine);
        }
    
        setTitle("Configuration de la machine");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(0, 1)); 
    
        Ressource[] sansDoublons = sansDoublons(ressourceDispo);
        
        if (machine instanceof Machine.Recolteuse) {
            configureRecolteuse(sansDoublons);
        } else if (machine instanceof Machine.Usine) {
            configureUsine();
        }
    
        pack();
        setLocationRelativeTo(null);
        // Ne pas appeler setVisible(true) ici, cela sera fait dans le SwingUtilities.invokeLater
    }
    
    private void configureRecolteuse(Ressource[] sansDoublons) {
        if (machine instanceof DropCollector) {
            add(new JLabel("Choisissez la ressource à récolter :"));
            for (Ressource ressource : sansDoublons) {
                if (ressource instanceof Pomme || ressource instanceof Banane) {
                    addRessourceButton(ressource, (DropCollector) machine);
                }
            }
        } else if (machine instanceof FruitPicker) {
            add(new JLabel("Choisissez la ressource à récolter :"));
            for (Ressource ressource : sansDoublons) {
                if (ressource instanceof Fraise || ressource instanceof Ananas || ressource instanceof Pasteque) {
                    addRessourceButton(ressource, (FruitPicker) machine);
                }
            }
        }
        addCancelButton();
    }
    
    private void addRessourceButton(Ressource ressource, Machine.Recolteuse recolteuse) {
        JButton ressourceDispButton = new JButton(ressource.getNom());
        ressourceDispButton.addActionListener(e -> {
            recolteuse.setRessourceARecolter(ressource);
            recolteuse.demarrerRecolte();

            dispose();
        });
        add(ressourceDispButton);
    }
    
    private void configureUsine() {
        add(new JLabel("Choisissez la recette à utiliser :"));
        for (String key : recette.getRecetteKeys()) {
            RecetteRessource recetteRessource = recette.getRecetteMenu(key.split("\\+")[0], key.split("\\+")[1]);
            if (recetteRessource != null) {
                addRecetteButton(recetteRessource);
            }
        }
        addCancelButton();
    }
    
    private void addRecetteButton(RecetteRessource recetteRessource) {
        JButton recetteButton = new JButton(recetteRessource.getNom());
        recetteButton.addActionListener(e -> {
            ((Machine.Usine) machine).setRecette(recetteRessource);
            ((Machine.Usine) machine).addRessource(recetteRessource);
            dispose();
        });
        add(recetteButton);
    }
    
    private void addCancelButton() {
        JButton cancelButton = new JButton("Annuler");
        cancelButton.addActionListener(e -> dispose());
        add(cancelButton);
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


