
package main.Modele ;


public class Case{
    // temporaire le temps qu'on implémente le fait d'avoir des machines, des ressources etc.. dans les cases
    // 1 -> Vide
    // 2 -> Marche
    // 3 -> Ressource
    // 4 -> Machine
    private TypeCase tcase ;

    public Case(TypeCase tcase){
        this.tcase = tcase ;
    }

    public TypeCase getTypeCase(){return this.tcase ;}
    public void setTypeCase(TypeCase typeCase) {
        this.tcase = typeCase ;
    }
}