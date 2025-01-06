package main.Modele;

public interface TypeCase {

    default Ressource getRessource() {
        return null; 
    }

    public static class CaseDepart implements TypeCase{

    }

} 
