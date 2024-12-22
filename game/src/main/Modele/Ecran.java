
package main.Modele ;


import javax.swing.JButton;

public abstract class Ecran {
    protected JButton exitButton ;

    public Ecran(){
        this.exitButton = new JButton(getText()) ;
        exitButton.addActionListener(e-> exitAction());
    }

    protected abstract String getText() ;
    protected abstract void exitAction() ;

}