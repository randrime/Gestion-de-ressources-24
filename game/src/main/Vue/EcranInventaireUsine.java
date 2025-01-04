package main.Vue;

import main.GamePanel;
import main.Modele.Joueur;
import main.Modele.Machine;

public class EcranInventaireUsine extends EcranInventaireMachine {
    public EcranInventaireUsine(GamePanel gamePanel, Machine.Usine usine, Joueur joueur) {
        super(gamePanel, usine, joueur);
    }

    @Override
    protected void initialiserUI() {
        pack(); // Ajuster la taille
        setVisible(true);
    } 
}
