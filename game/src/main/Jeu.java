package main ;

<<<<<<< HEAD
import javax.swing.*;

import main.Modele.*;

public class Jeu {
=======
import main.Modele.*;
import main.Vue.*;


public class Jeu {
    
>>>>>>> 5804ef524581e32dacb967d033ae42a3776681dd
    private Carte carte ;
    private Joueur joueur ;
    // private MenuPrincipal mp ;

<<<<<<< HEAD

    public static void main(String[] args) {
        JFrame frame = new JFrame("Fenêtre avec Bouton");
        JButton button = new JButton("Cliquez-moi");

        frame.setSize(400, 200); // Fixer une taille pour la fenêtre
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(button); // Ajouter le bouton à la fenêtre
        frame.setVisible(true); // Afficher la fenêtre
=======
    public static void main(String[] args) throws Exception {
        ViewJeu.afficheJeu();
>>>>>>> 5804ef524581e32dacb967d033ae42a3776681dd
    }
}


