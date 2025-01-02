package main.Vue;

import java.awt.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import javax.swing.*;
import main.GamePanel;

public class MenuPrincipal extends Ecran{
    private static JLabel title = new JLabel("Titre du jeu") ;
    protected JButton continueGame ;
    protected JButton play ;
    protected JButton settings ;
    private EcranHandler mainEcran ; 
    public static final String SAVE_FILE = "sauvegarde.txt"; 

    public MenuPrincipal(EcranHandler mainEcran){
        this.mainEcran = mainEcran; 

        //Bouton pour sauvegarder la partie
        this.continueGame = new JButton("Continuer une partie") ;
        continueGame.addActionListener(e -> loadGame());
        continueGame.setEnabled(new File(SAVE_FILE).exists()); // Active le bouton seulement si une sauvegarde existe

        //Bouton pour démarrer une nouvelle partie
        this.play = new JButton("Jouer") ;
        play.addActionListener(e->{  // ajouter un événement au bouton "Jouer"
            GamePanel newGamePanel = new GamePanel(); 
            mainEcran.setJeuPanel(newGamePanel);
            mainEcran.startGame(); // méthode pour démarrer le jeu
            setVisible(false); // cache le menu principal
        });

        //Bouton pour accéder à l'écran réglage
        this.settings = new JButton("Réglages") ;
        settings.addActionListener(e -> openSettings());

        // On set le layout pour avoir des boutons qui s'affiche en colonne
        setLayout(new BoxLayout(this,BoxLayout.Y_AXIS));
        
        // On centre les boutons et le titre (horizontalement)
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        continueGame.setAlignmentX(Component.CENTER_ALIGNMENT);
        play.setAlignmentX(Component.CENTER_ALIGNMENT);
        settings.setAlignmentX(Component.CENTER_ALIGNMENT);
        exitButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        // On ajoute les boutons et le titre avec une marge entre eux
        addWithMargin(title, 100);
        addWithMargin(continueGame, 10);
        addWithMargin(play, 10);
        addWithMargin(settings, 10);
        addWithMargin(exitButton, 10);
    }

    private void addWithMargin(JComponent component, int margin) {
        add(component);
        add(Box.createVerticalStrut(margin));
    }

    @Override
    protected String getText(){
        return "Quitter" ;
    }

    @Override
    protected void exitAction(){
        //Proposer de sauvegarder avant de quitter le jeu
        int choix = JOptionPane.showConfirmDialog(this,"Voulez-vous sauvegarder la partie avant de quitter ?", "Sauvegarder", JOptionPane.YES_NO_CANCEL_OPTION); 

        //Si oui
        if(choix == JOptionPane.YES_OPTION){
            saveGame(); 
        }
        
        //Si non
        if(choix != JOptionPane.CANCEL_OPTION){
            System.exit(0);
        }
    }

    // ----------------------------------------- MÉTHODES AUXILIAIRES ----------------------------------------
    
    private void loadGame(){
        try(BufferedReader reader = new BufferedReader(new FileReader(SAVE_FILE))){
            // Lire le contenu du fichier et restaurer l'état du jeu
            mainEcran.loadSavedGame(reader);
            setVisible(false);
        } catch (IOException e){
            JOptionPane.showMessageDialog(this, "Erreur lors du chargement de la sauvegarde", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void saveGame(){
        try(PrintWriter writer = new PrintWriter(new FileWriter(SAVE_FILE))){
            // Écrire l'état actuel du jeu dans le fichier
            mainEcran.saveCurrentGame(writer);
        } catch (IOException e){
            JOptionPane.showMessageDialog(this, "Erreur lors de la sauvegarde", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    // --------------------------------------- ÉCRAN RÉGAGLE ---------------

    private void openSettings() {
        EcranReglages ecranReglages = new EcranReglages(this);
        ecranReglages.setVisible(true);
        this.setVisible(false);
    }


    // ------------------------GETTERS-----------------------
    public JButton getContinueGame(){ return this.continueGame; }  
    
}
