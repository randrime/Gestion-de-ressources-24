package main.Vue;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import main.GamePanel;

import java.awt.BorderLayout;

public class EcranMarche extends JPanel {
    private GamePanel gamePanel;

    public EcranMarche(GamePanel gamePanel) {
        this.gamePanel = gamePanel;
        setLayout(new BorderLayout());
        setBounds(100, 100, 400, 300);
        setVisible(false);

        JLabel titre = new JLabel("Marché", SwingConstants.CENTER);
        add(titre, BorderLayout.NORTH);

        JButton fermer = new JButton("Fermer");
        fermer.addActionListener(e -> gamePanel.fermerEcranMarche());
        add(fermer, BorderLayout.SOUTH);
    }
}

