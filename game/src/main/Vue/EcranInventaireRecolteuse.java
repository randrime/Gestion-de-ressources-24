package main.Vue;

import javax.swing.JFrame;
import main.Modele.DropCollector;
import main.Modele.Joueur;
import main.Modele.Machine;

public class EcranInventaireRecolteuse extends EcranInventaireMachine{
    private DropCollector dropCollector ; 

    public EcranInventaireRecolteuse(Machine machine, Joueur joueur) {
        super(machine, joueur);
    }

    @Override
    protected String getText() {
        return "Fermer";
    }

    @Override
    protected void exitAction() {
        dispose();
    }
}