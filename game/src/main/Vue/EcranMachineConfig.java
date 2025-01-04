package main.Vue;

import java.awt.*;
import javax.swing.*;
import main.Modele.*;

public class EcranMachineConfig extends JFrame {
    private Machine machine; 

    public EcranMachineConfig(Machine machine) {
        this.machine = machine; 

        setTitle("Configuration de la machine");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(0, 1)); 

    if (machine instanceof Machine.Recolteuse) {
        // Pour DROPCOLLECTOR :
        if (machine instanceof DropCollector) {
            add(new JLabel("Choisissez la ressource à récolter :"));
            //Pour POMME :
            JButton pommeButton = new JButton("Pomme");
            pommeButton.addActionListener(e -> {
                Ressource ressource = new Pomme("Pomme", 1, 5);
                ((Machine.Recolteuse) machine).addToInventory(ressource);
                dispose(); 
            });
            add(pommeButton);

            //Pour BANANE :
            JButton bananeButton = new JButton("Banane");
            bananeButton.addActionListener(e -> {
                Ressource ressource = new Banane("Banane", 1, 5);
                ((Machine.Recolteuse) machine).addToInventory(ressource);
                dispose(); 
            });
            add(bananeButton);
            
            //Bouton annuler:
            JButton cancelButton = new JButton("Annuler");
            cancelButton.addActionListener(e -> dispose());
            add(cancelButton);

            
            setVisible(true); 

        // Pour FRUITPICKER :
        } else if (machine instanceof FruitPicker) {
            add(new JLabel("Choisissez la ressource à récolter :"));

            //Pour FRAISE :
            JButton fraiseButton = new JButton("Fraise");
            fraiseButton.addActionListener(e -> {
                Ressource ressource = new Fraise("Fraise", 1, 5);
                ((Machine.Recolteuse) machine).addToInventory(ressource);
                dispose(); 
            });
            add(fraiseButton);

            //Pour PASTEQUE :             
            JButton pastequeButton = new JButton("Pastèque");
            pastequeButton.addActionListener(e -> {
                Ressource ressource = new Pasteque("Pastèque", 1, 5);
                ((Machine.Recolteuse) machine).addToInventory(ressource);
                dispose(); 
            });
            add(pastequeButton);

            //Pour ANANAS :             
            JButton ananasButton = new JButton("Ananas");
            ananasButton.addActionListener(e -> {
                Ressource ressource = new Ananas("Ananas", 1, 5);
                ((Machine.Recolteuse) machine).addToInventory(ressource);
                dispose(); 
            });
            add(ananasButton);

            //Bouton annuler: 
            JButton cancelButton = new JButton("Annuler");
            cancelButton.addActionListener(e -> dispose());
            add(cancelButton);
            
            setVisible(true); 
            }
        
        
    }
    // Pour les USINES :
    else if (machine instanceof Machine.Usine) {
        add(new JLabel("Choisissez la recette à utiliser :"));
        // Ajouter des boutons pour chaque recette disponible
        // et un listener pour définir la recette de l'usine
    }
}

}
