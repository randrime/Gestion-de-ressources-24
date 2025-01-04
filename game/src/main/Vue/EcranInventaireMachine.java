package main.Vue;

import javax.swing.*;
import main.GamePanel;
import main.Modele.Joueur;
import main.Modele.Machine;

public abstract class EcranInventaireMachine extends JDialog {
    protected GamePanel gamePanel;
    protected Machine machine;
    protected Joueur joueur;

    public EcranInventaireMachine(GamePanel gamePanel, Machine machine, Joueur joueur) {
        this.gamePanel = gamePanel;
        this.machine = machine;
        this.joueur = joueur;

        setTitle("Inventaire de la Machine");
        setSize(400, 300);
        setLocationRelativeTo(gamePanel);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));

        initialiserUI();
    }

     // Initialisation de l'interface utilisateur
    protected abstract void initialiserUI();
}
