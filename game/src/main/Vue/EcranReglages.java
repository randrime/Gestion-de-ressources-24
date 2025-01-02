package main.Vue;

import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class EcranReglages extends Ecran {
    private MenuPrincipal menuPrincipal;
    private JCheckBox fullscreenCheckbox;

    public EcranReglages(MenuPrincipal menuPrincipal) {
        this.menuPrincipal = menuPrincipal;
        // Configuration du layout vertical
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        
        // Ajout du titre "Réglages"
        add(createLabel("Réglages", 24));
        add(Box.createVerticalStrut(30));
        
         
        // checkbox pour le mode plein écran
        fullscreenCheckbox = new JCheckBox("Plein écran");
        fullscreenCheckbox.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(fullscreenCheckbox);
        add(Box.createVerticalStrut(20));
        
        //bouton pour sauvegarder les réglages
        add(createButton("Sauvegarder les réglages", e -> saveSettings()));
        add(Box.createVerticalStrut(20));
        
        // bouton de retour
        exitButton.setText("Retour");
        exitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(exitButton);
        
        // Ajout de cet écran au conteneur parent
        menuPrincipal.getParent().add(this);
    }

    @Override
    protected String getText() {
        return "Retour";
    }

    @Override
    protected void exitAction() {
        setVisible(false);
        menuPrincipal.setVisible(true);
        menuPrincipal.requestFocusInWindow();
    }
    
    // --------------------------------- MÉTHODES AUXILIAIRES ---------------------------------

    // Méthode pour sauvegarder les réglages 
    private void saveSettings() {
        boolean fullscreen = fullscreenCheckbox.isSelected();
        try (PrintWriter writer = new PrintWriter(new FileWriter("settings.txt"))) {
            writer.println("fullscreen=" + fullscreen);
            JOptionPane.showMessageDialog(this, "Réglages sauvegardés avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Erreur lors de la sauvegarde des réglages : " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }  

    // Méthode pour créer un JLabel
    private JLabel createLabel(String text, int fontSize) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, fontSize));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
    }
 
     // Méthode pour créer un JButton
    private JButton createButton(String text, java.awt.event.ActionListener listener) {
        JButton button = new JButton(text);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.addActionListener(listener);
        return button;
    }
}
