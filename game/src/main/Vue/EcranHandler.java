package main.Vue;

import javax.swing.*;

import main.GamePanel;
import main.Modele.Ananas;
import main.Modele.Banane;
import main.Modele.Carte;
import main.Modele.Case;
import main.Modele.CaseRessource;
import main.Modele.Fraise;
import main.Modele.JamFactory;
import main.Modele.Joueur;
import main.Modele.Machine;
import main.Modele.Pasteque;
import main.Modele.Pomme;
import main.Modele.Ressource;

import java.awt.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

public class EcranHandler{
    protected static JFrame gameFrame = new JFrame("Titre du jeu");
    private Dimension dimension = java.awt.Toolkit.getDefaultToolkit().getScreenSize() ;
    private GamePanel jeuPanel;
    private NavBar navBar ;
    private static MenuPrincipal mp ; 


    public EcranHandler() {
        mp = new MenuPrincipal(this);
        this.jeuPanel = new GamePanel(); // Affichage de l'écran de Jeu
        this.navBar = new NavBar(mp,jeuPanel) ;
    }

    // --------------------------- MÉTHODE POUR AFFICHER LE JEU ----------------------------

    public void afficheJeu() {
        // POUR L AFFICHAGE DE LA FENETRE
        // Pour dire que lorsque qu'on clique sur la croix de la fenêtre, on ferme la fenêtre
        gameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Pour mettre la taille de la fenêtre au dimension de l'écran de jeu mais on peut la changer si besoin
        gameFrame.setSize(dimension);
        
        // Afficher le menu principal
        afficherMenuPrincipal();
    
        gameFrame.setLocationRelativeTo(null);
        gameFrame.setVisible(true); // Rendre la fenêtre visible
    }
    
    // ---------------------------- MÉTHODE POUR L AFFICHAGE DU MENU  -----------------------------

    private void afficherMenuPrincipal() {
        // Faire apparaître le MenuPrincipal
        mp.setVisible(true);
        // Pour centrer les éléments de MenuPrincipal verticalement
        gameFrame.setLayout(new GridBagLayout());
        gameFrame.add(mp);
        // Mettre à jour et redessiner la fenêtre
        gameFrame.revalidate();
        gameFrame.repaint();
    }

    // ------------------------- MÉTHODE POUR INITIALISER LE JEU -------------------------------

    public void startGame() {
        // là ça démarre la dernière partie qu'on a lancé
        jeuPanel.setVisible(true);
        navBar.setVisible(true);
        gameFrame.setLayout(new BorderLayout());
         // ajouter la carte de jeu au centre de la fenêtre + la navBar
        gameFrame.add(jeuPanel, BorderLayout.CENTER);
        gameFrame.add(navBar, BorderLayout.WEST) ;
         // mettre à jour et redessiner la fenêtre
        gameFrame.revalidate();
        gameFrame.repaint();
         // pour que le clavier fonctionne
        jeuPanel.requestFocusInWindow();
         // appel de la fonction dans ViewJeuPanel pour démarrer la logique du jeu 
        jeuPanel.startGameThread();
        // System.out.println("Jeu démarré"); // pour vérifier si le jeu est démarrer
        
    }

    // ------------------------------------- MÉTHODES POUR LA SAUVEGARDE DE LA PARTIE ---------------------------------

   public void saveCurrentGame(PrintWriter writer) {
    Joueur joueur = jeuPanel.getJoueur();
    Carte carte = jeuPanel.getCarte();

    writer.println("JoueurX:" + joueur.getJoueurX());
    writer.println("JoueurY:" + joueur.getJoueurY());
    writer.println("Argent:" + joueur.getArgent());
    writer.println("CarteLargeur:" + carte.getLargeur());
    writer.println("CarteLongueur:" + carte.getLongueur());

    // Sauvegarder l'état des cases
    for (int i = 0; i < carte.getLargeur(); i++) {
        for (int j = 0; j < carte.getLongueur(); j++) {
            Case caseActuelle = carte.getCases()[i][j];
            writer.println("Case:" + i + "," + j + "," + caseActuelle.getType());
            if (caseActuelle.getTypeCase() != null) {
                writer.println("Machine:" + i + "," + j + "," + caseActuelle.getTypeCase().getClass().getSimpleName());
            }
            if (caseActuelle instanceof CaseRessource) {
                CaseRessource caseRessource = (CaseRessource) caseActuelle;
                writer.println("Ressource:" + i + "," + j + "," + caseRessource.getRessource().getNom());
            }
        }
    }

    writer.flush();
}

public void loadSavedGame(BufferedReader reader) throws IOException {
    String ligne;
    int joueurX = 0, joueurY = 0, argent = 0;
    int carteLargeur = 0, carteLongueur = 0;
    Carte nouvelleCarte = null;
    Joueur nouveauJoueur = null;

    while ((ligne = reader.readLine()) != null) {
        String[] parts = ligne.split(":");
        switch (parts[0]) {
            case "JoueurX":
                joueurX = Integer.parseInt(parts[1]);
                break;
            case "JoueurY":
                joueurY = Integer.parseInt(parts[1]);
                break;
            case "Argent":
                argent = Integer.parseInt(parts[1]);
                break;
            case "CarteLargeur":
                carteLargeur = Integer.parseInt(parts[1]);
                break;
            case "CarteLongueur":
                carteLongueur = Integer.parseInt(parts[1]);
                nouvelleCarte = new Carte(carteLargeur, carteLongueur);
                nouveauJoueur = new Joueur("Joueur", joueurX, joueurY, 1, argent);
                break;
            case "Case":
            case "Machine":
            case "Ressource":
                if (nouvelleCarte != null) {
                    String[] data = parts[1].split(",");
                    int i = Integer.parseInt(data[0]);
                    int j = Integer.parseInt(data[1]);
                    if (parts[0].equals("Case")) {
                        nouvelleCarte.getCases()[i][j] = new Case(Integer.parseInt(data[2]));
                    } else if (parts[0].equals("Machine")) {
                        nouvelleCarte.getCases()[i][j].setTypeCase(createMachine(data[2]));
                    } else if (parts[0].equals("Ressource")) {
                        nouvelleCarte.getCases()[i][j] = new CaseRessource(createRessource(data[2]));
                    }
                }
                break;
        }
    }

    this.jeuPanel = new GamePanel(nouvelleCarte, nouveauJoueur);
    startGame();
}

private Machine createMachine(String machineName) {
    // Créer et retourner l'instance de machine appropriée basée sur le nom
    // Par exemple:
    if (machineName.equals("JamFactory")) {
        return new JamFactory();
    }
    // Ajouter d'autres types de machines si nécessaire
    return null;
}


private Ressource createRessource(String ressourceName) {
    switch (ressourceName) {
        case "fraise":
            return new Fraise("fraise", 1, 4);
        case "pomme":
            return new Pomme("pomme", 1, 2);
        case "ananas":
            return new Ananas("ananas", 1, 3);
        case "banane":
            return new Banane("banane", 1, 6);
        case "pasteque":
            return new Pasteque("pasteque", 1, 4);
        default:
            throw new IllegalArgumentException("Type de ressource inconnu : " + ressourceName);
    }

}

}


