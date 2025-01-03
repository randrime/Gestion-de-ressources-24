package main.Vue;

import main.Modele.Joueur;
import main.Modele.Machine;

public class EcranInventaireUsine extends EcranInventaireMachine{
    
    public EcranInventaireUsine(Machine.Usine usine, Joueur joueur) {
        super(usine, joueur); 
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
