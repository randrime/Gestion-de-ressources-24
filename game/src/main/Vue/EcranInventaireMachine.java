package main.Vue;

import javax.swing.*;
import java.awt.*;
import main.Modele.Machine;
import main.Modele.Joueur;

public class EcranInventaireMachine extends Ecran {
    protected Machine machine;
    protected Joueur joueur;

    public EcranInventaireMachine(Machine machine, Joueur joueur) {
        this.machine = machine;
        this.joueur = joueur;
        setTitle("Inventaire de la machine");
        setSize(400, 300);
        setLayout(new BorderLayout());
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
