
package main.Modele ;


public class Case{
    // temporaire le temps qu'on implémente le fait d'avoir des machines, des ressources etc.. dans les cases
    protected int typeCase ;
    // 1 -> Vide
    // 2 -> Marche
    // 3 -> Ressource
    // 4 -> Machine
    private TypeCase tcase ;

    public Case(int type){
        this.typeCase=type ;
    }

    public Case(TypeCase tcase){
        this.tcase = tcase ;
    }

    public TypeCase getTypeCase(){return this.tcase ;}
    public int getType(){return typeCase ;}
    public void setTypeCase(TypeCase typeCase) {
        this.tcase = typeCase ;
    }
}