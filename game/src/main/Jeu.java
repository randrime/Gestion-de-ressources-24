package main ;

import main.Modele.*;
import main.Vue.ViewJeu;

public class Jeu {
    protected static Carte carte = new Carte(20, 38);
    private Joueur joueur ;
    // private MenuPrincipal mp ;

    public static void main(String[] args) throws Exception {
        ViewJeu.afficheJeu();
    }
}


