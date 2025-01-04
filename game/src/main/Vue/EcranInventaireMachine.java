package main.Vue;

import javax.swing.*;
import java.awt.*;
import main.Modele.Machine;
import main.GamePanel;
import main.Modele.Joueur;

public class EcranInventaireMachine extends Ecran {
    protected Machine machine;
    protected Joueur joueur;
    private GamePanel gamePanel;

    public EcranInventaireMachine(Machine machine, Joueur joueur) {
        this.machine = machine;
        this.joueur = joueur;
        this.gamePanel = gamePanel; 
          
        // Ajout du titre "Réglages"
        add(createLabel("Réglages", 24));
        add(Box.createVerticalStrut(30));
        setSize(400, 300);
        setLayout(new BorderLayout());
    }

    @Override
    protected String getText() {
        return "Fermer";
    }

    @Override
    protected void exitAction() {
    }
}
