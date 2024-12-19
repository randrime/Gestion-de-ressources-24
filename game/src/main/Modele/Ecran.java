<<<<<<< HEAD
package main.Modele ; 
=======
package main.Modele ;
>>>>>>> 5804ef524581e32dacb967d033ae42a3776681dd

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