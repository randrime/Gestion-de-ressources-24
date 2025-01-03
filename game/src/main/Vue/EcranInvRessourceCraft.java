package main.Vue;

import main.GamePanel;
import main.Vue.ViewInventaire.InvRessource;

public class EcranInvRessourceCraft extends Ecran{
    private InvRessource invRessource ;
    private EcranRecette ecranRecette ;
    private GamePanel gamePanel ;

    public EcranInvRessourceCraft(GamePanel gamePanel){
        this.invRessource = new InvRessource(gamePanel) ;
        this.ecranRecette = new EcranRecette() ;
    }



    @Override
    protected String getText() {
       return "Fermer" ;
    }

    @Override
    protected void exitAction() {

    }

}
