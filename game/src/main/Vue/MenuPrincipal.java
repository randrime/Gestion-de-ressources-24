package main.Vue;

import java.awt.*;
import javax.swing.*;

public class MenuPrincipal extends Ecran{
    private static JLabel title = new JLabel("Titre du jeu") ;
    protected JButton save ;
    protected JButton play ;
    protected JButton settings ;

    public MenuPrincipal(EcranHandler MainEcran){
        this.save = new JButton("Continuer une partie") ;
        save.addActionListener(null);
        this.play = new JButton("Jouer") ;
        play.addActionListener(e->{  // ajouter un événement au bouton "Jouer"
            MainEcran.startGame(); // méthode pour démarrer le jeu
            setVisible(false); // cache le menu principal
        });
        this.settings = new JButton("Réglages") ;
        settings.addActionListener(null);

        // On set le layout pour avoir des boutons qui s'affiche en colonne
        setLayout(new BoxLayout(this,BoxLayout.Y_AXIS));
        // On centre les boutons et le titre (horizontalement)
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        save.setAlignmentX(Component.CENTER_ALIGNMENT);
        play.setAlignmentX(Component.CENTER_ALIGNMENT);
        settings.setAlignmentX(Component.CENTER_ALIGNMENT);
        exitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        // On ajoute les boutons et le titre avec une marge entre eux
        addWithMargin(title, 100);
        addWithMargin(save, 10);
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
        System.exit(JFrame.EXIT_ON_CLOSE);
    }

}
