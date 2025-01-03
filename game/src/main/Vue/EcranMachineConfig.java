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

        // Pour DROPCOLLECTOR :
        if (machine instanceof DropCollector) {
            add(new JLabel("Choisissez la ressource à récolter :"));
            //Pour POMME :
            JButton pommeButton = new JButton("Pomme");
            pommeButton.addActionListener(e -> {
                ((DropCollector) machine).setRessource(new Pomme("Pomme", 1, 5)); 
                dispose(); 
            });
            add(pommeButton);

            //Pour BANANE :
            JButton bananeButton = new JButton("Banane");
            bananeButton.addActionListener(e -> {
                ((DropCollector) machine).setRessource(new Banane("Banane", 1, 6)); 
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
                ((FruitPicker) machine).setRessource(new Fraise("Fraise", 10, 4)); 
                dispose(); 
            });
            add(fraiseButton);

            //Pour PASTEQUE :             
            JButton pastequeButton = new JButton("Pastèque");
            pastequeButton.addActionListener(e -> {
                ((FruitPicker) machine).setRessource(new Pasteque("Pastèque", 10, 7)); 
                dispose(); 
            });
            add(pastequeButton);

            //Pour ANANAS :             
            JButton ananasButton = new JButton("Ananas");
            ananasButton.addActionListener(e -> {
                ((FruitPicker) machine).setRessource(new Ananas("Ananas", 10, 7)); 
                dispose(); 
            });
            add(pastequeButton);

            //Bouton annuler: 
            JButton cancelButton = new JButton("Annuler");
            cancelButton.addActionListener(e -> dispose());
            add(cancelButton);
            
            setVisible(true); 
        }
        
    }
}
