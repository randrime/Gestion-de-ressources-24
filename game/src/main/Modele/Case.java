<<<<<<< HEAD
package main.Modele ; 
=======
package main.Modele ;
>>>>>>> 5804ef524581e32dacb967d033ae42a3776681dd

public class Case{
    // temporaire le temps qu'on implémente le fait d'avoir des machines, des ressources etc.. dans les cases
    protected int typeCase ;

    public Case(int type){
        this.typeCase=type ;
    }

    public int getType(){return typeCase ;}
}