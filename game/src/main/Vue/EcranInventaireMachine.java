package main.Vue;

import main.GamePanel;
import main.Modele.Joueur;
import main.Modele.Machine;

public class EcranInventaireMachine extends Ecran {
    protected Machine machine;
    protected Joueur joueur;
    private GamePanel gamePanel;

    public EcranInventaireMachine(GamePanel gamePanel, Machine machine, Joueur joueur) {
        this.machine = machine;
        this.joueur = joueur;
        this.gamePanel = gamePanel; 
    }

    @Override
    protected String getText() {
        return "Fermer";
    }

    @Override
    protected void exitAction() {
    }
}
