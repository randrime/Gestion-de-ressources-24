
package main.Modele ;


public class Case{
    // temporaire le temps qu'on implémente le fait d'avoir des machines, des ressources etc.. dans les cases
    protected int typeCase ;

    public Case(int type){
        this.typeCase=type ;
    }

    public int getType(){return typeCase ;}
}