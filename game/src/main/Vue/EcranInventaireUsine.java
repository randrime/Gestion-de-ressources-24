package main.Vue;

import main.GamePanel;
import main.Modele.Joueur;
import main.Modele.Machine;

public class EcranInventaireUsine extends EcranInventaireMachine {
    public EcranInventaireUsine(GamePanel gamePanel, Machine.Usine usine, Joueur joueur) {
        super(gamePanel,usine, joueur);

        // Afficher la recette actuelle de l'usine
        // Afficher les ingrédients nécessaires
        // Afficher le stock de ressources produites
        // Ajouter des boutons pour transférer les ressources produites au joueur
    }
}