
package main.Vue ;


import javax.swing.JButton;
import javax.swing.JPanel;

public abstract class Ecran extends JPanel {
    protected JButton exitButton ;

    public Ecran(){
        this.exitButton = new JButton(getText()) ;
        exitButton.addActionListener(e-> exitAction());
    }

    protected abstract String getText() ;
    protected abstract void exitAction() ;

}