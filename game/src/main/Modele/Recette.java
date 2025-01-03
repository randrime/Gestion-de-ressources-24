package main.Modele;

import java.util.HashMap;

public class Recette {
    private HashMap<String, RecetteRessource> recettes = new HashMap<>() ;
    
    public Recette(){
        //Recette craft
        recettes.put("pomme+fraise", new RecetteRessource("pomaise",1,10)) ;
        recettes.put("pomme+ananas", new RecetteRessource("ananamme",1,10)) ;
        recettes.put("pomme+pastèque", new RecetteRessource("paspomme",1,10)) ;
        recettes.put("pomme+banane", new RecetteRessource("pomane",1,10)) ;
        recettes.put("banane+fraise", new RecetteRessource("fraisane",1,10)) ;
        recettes.put("banane+ananas", new RecetteRessource("bananas",1,10)) ;
        recettes.put("banane+pastèque", new RecetteRessource("bastèque",1,10)) ;
        recettes.put("fraise+ananas", new RecetteRessource("franas",1,10)) ;
        recettes.put("fraise+pastèque", new RecetteRessource("fraistèque",1,10)) ;
        recettes.put("pastèque+ananas", new RecetteRessource("pasnanas",1,10)) ;
        //Recette Usine
        
    }

    public RecetteRessource getRecetteRessource(String ressource1, String ressource2){
        String key1 = ressource1 +"+"+ ressource2 ;
        String key2 =ressource2 +"+"+ ressource1 ;

        if (recettes.containsKey(key1)) {
            return recettes.get(key1) ;
        } else if (recettes.containsKey(key2)) {
            return recettes.get(key2) ;
        }
        return null ;
    }


}
