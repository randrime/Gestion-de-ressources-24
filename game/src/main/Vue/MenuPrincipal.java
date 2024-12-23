package main.Vue;

import java.awt.*;
import javax.swing.*;
import main.Modele.Ecran;

public class MenuPrincipal extends Ecran{
    private static JLabel title = new JLabel("Titre du jeu") ;
    private JPanel menu = new JPanel() ;
    protected JButton save ;
    protected JButton play ;
    protected JButton settings ;
    private ViewJeu viewJeu ; 

    public MenuPrincipal(ViewJeu viewJeu){
        this.viewJeu = viewJeu ; 
        this.save = new JButton("Continuer une partie") ;
        save.addActionListener(null);
        this.play = new JButton("Jouer") ;
        play.addActionListener(e->{  // ajouter un événement au bouton "Jouer"
            this.viewJeu.startGame(); // méthode pour démarrer le jeu
            menu.setVisible(false); // cache le menu principal
        });
        this.settings = new JButton("Réglages") ;
        settings.addActionListener(null);
    }

    @Override
    protected String getText(){
        return "Quitter" ;
    }

    @Override
    protected void exitAction(){
        System.exit(JFrame.EXIT_ON_CLOSE);
    }

    
    
    public JPanel showMP(){
        // On set le layout pour avoir des boutons qui s'affiche en colonne
        menu.setLayout(new BoxLayout(menu,BoxLayout.Y_AXIS));
        // On centre les boutons et le titre (horizontalement)
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        save.setAlignmentX(Component.CENTER_ALIGNMENT);
        play.setAlignmentX(Component.CENTER_ALIGNMENT);
        settings.setAlignmentX(Component.CENTER_ALIGNMENT);
        exitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        // On ajoute les boutons et le titre avec une marge entre eux
        menu.add(title) ;
        menu.add(Box.createVerticalStrut(100));
        menu.add(save);
        menu.add(Box.createVerticalStrut(10));
        menu.add(play);
        menu.add(Box.createVerticalStrut(10));
        menu.add(settings);
        menu.add(Box.createVerticalStrut(10));
        menu.add(exitButton);

        return menu;
    }

}
