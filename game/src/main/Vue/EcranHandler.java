package main.Vue;

import java.awt.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import javax.swing.*;
import main.GamePanel;
import main.Modele.Ananas;
import main.Modele.Banane;
import main.Modele.Carte;
import main.Modele.Case;
import main.Modele.CaseMarche;
import main.Modele.CocktailMaker;
import main.Modele.DropCollector;
import main.Modele.Fraise;
import main.Modele.FruitMixer;
import main.Modele.FruitPicker;
import main.Modele.JamFactory;
import main.Modele.Joueur;
import main.Modele.Machine;
import main.Modele.Pasteque;
import main.Modele.Pomme;
import main.Modele.Ressource;
import main.Modele.TypeCase;
import main.Modele.TypeCase.CaseDepart;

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
        NavBar nav = new NavBar(mp, jeuPanel); 
        gameFrame.add(nav, BorderLayout.WEST) ;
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

    writer.println("Argent:" + joueur.getArgent());
    writer.println("InventaireMachine:");
    // Sauvegarder l'état de l'invenaire
    for (int i = 0; i < joueur.getInvMachines().length; i++) {
        Machine machine = joueur.getInvMachines()[i];
        if (machine != null) {
            writer.println("InvMachine:" + i + "," + machine.getClass().getSimpleName());
        }
    }

    writer.println("InventaireRessource :");
    writer.println("CarteLargeur:" + carte.getLargeur());
    writer.println("CarteLongueur:" + carte.getLongueur());

    // Sauvegarder l'état des cases
    for (int i = 0; i < carte.getLargeur(); i++) {
        for (int j = 0; j < carte.getLongueur(); j++) {
            Case caseActuelle = carte.getCases()[i][j];
            writer.println("Case:" + i + "," + j + "," + caseActuelle.getTypeCase());
            if (caseActuelle.getTypeCase() instanceof Machine ) {
                writer.println("Machine:" + i + "," + j + "," + caseActuelle.getTypeCase().getClass().getSimpleName());
            }
            if (caseActuelle.getTypeCase() instanceof Ressource) {
                Ressource caseRessource = (Ressource) caseActuelle.getTypeCase();
                writer.println("Ressource:" + i + "," + j + "," + caseRessource.getNom() );
            }
            if (caseActuelle.getTypeCase() instanceof CaseMarche) {
                writer.println("CaseMarche:" + i + "," + j + "," + caseActuelle.getTypeCase().getClass().getSimpleName() );
            }
            if (caseActuelle.getTypeCase() instanceof TypeCase.CaseDepart) {
                writer.println("CaseDepart:" + i + "," + j + "," + caseActuelle.getTypeCase().getClass().getSimpleName() );
            }
        }
    }

    writer.flush();
}

public void loadSavedGame(BufferedReader reader) throws IOException {
    String ligne;
    int argent = 0;
    Carte nouvelleCarte = jeuPanel.getCarte();
    ArrayList<Machine> machinesChargees = new ArrayList<>();


    while ((ligne = reader.readLine()) != null) {
        String[] parts = ligne.split(":");
        switch (parts[0]) {
            case "Argent":
                argent = Integer.parseInt(parts[1]);
                break;
            // case "Case":
            // TODO : à tester quand on pourra acheter des machines
            case "InvMachine":
                String[] machineData = parts[1].split(",");
                int index = Integer.parseInt(machineData[0]);
                String machineType = machineData[1];
                Machine loadedMachine = createMachine(machineType);
                machinesChargees.add(loadedMachine); 
                jeuPanel.getJoueur().getInvMachines()[index] = loadedMachine; 
                break;
            case "CaseMarche" :
            case "Machine":
            case "Ressource":
                if (nouvelleCarte != null) {
                    String[] data = parts[1].split(",");
                    int i = Integer.parseInt(data[0]);
                    int j = Integer.parseInt(data[1]);
                    if (parts[0].equals("Case")) {
                        nouvelleCarte.getCases()[i][j].setTypeCase(null); 
                    } else if (parts[0].equals("CaseDepart")) {
                        nouvelleCarte.getCases()[i][j].setTypeCase(new CaseDepart());
                    } else if (parts[0].equals("CaseMarche")) {
                        nouvelleCarte.getCases()[i][j].setTypeCase(new CaseMarche());
                    } else if (parts[0].equals("Machine")) {
                        nouvelleCarte.getCases()[i][j].setTypeCase(createMachine(data[2]));
                    } else if (parts[0].equals("Ressource")) {
                        nouvelleCarte.getCases()[i][j].setTypeCase(createRessource(data[2]));
                    }
                }
                break;
        }
    }

    this.jeuPanel = new GamePanel(nouvelleCarte);
    this.navBar = new NavBar(mp, jeuPanel); 
    startGame();
}

// TODO : changer les new en copiant les machines sur la carte (en gos garder la même machine et pas en créer une nouvelle)
private Machine createMachine(String machineName) {
    for (Machine machine : jeuPanel.getJoueur().getInvMachines()) {
        if (machine != null && machine.getClass().getSimpleName().equals(machineName)) {
            return machine; // Retourne l'instance existante
        }
    }

    // Si aucune machine correspondante n'est trouvée, en crée une nouvelle
    switch (machineName) {
        case "JamFactory":
            return new JamFactory(jeuPanel.getJoueur());
        case "FruitPicker":
            return new FruitPicker(jeuPanel.getJoueur());
        case "DropCollector":
            return new DropCollector(jeuPanel.getJoueur());
        case "FruitMixer":
            return new FruitMixer(jeuPanel.getJoueur());
        case "CocktailMaker":
            return new CocktailMaker(jeuPanel.getJoueur());
        default:
            throw new IllegalArgumentException("Machine inconnue : " + machineName);
    }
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

// ----------------------------SETTERS----------------------
public void setJeuPanel(GamePanel jeuPanel) {
    this.jeuPanel = jeuPanel;
}


}


