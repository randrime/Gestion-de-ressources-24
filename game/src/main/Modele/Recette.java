package main.Modele;

import java.util.HashMap;

public class Recette {
    private HashMap<String, RecetteRessource> recetteCraft = new HashMap<>() ;
    
    public Recette(){
        //Recette craft
        recetteCraft.put("pomme+fraise", new RecetteRessource("pomaise",1,10)) ;
        recetteCraft.put("pomme+ananas", new RecetteRessource("ananamme",1,10)) ;
        recetteCraft.put("pomme+pastèque", new RecetteRessource("paspomme",1,10)) ;
        recetteCraft.put("pomme+banane", new RecetteRessource("pomane",1,10)) ;
        recetteCraft.put("banane+fraise", new RecetteRessource("fraisane",1,10)) ;
        recetteCraft.put("banane+ananas", new RecetteRessource("bananas",1,10)) ;
        recetteCraft.put("banane+pastèque", new RecetteRessource("bastèque",1,10)) ;
        recetteCraft.put("fraise+ananas", new RecetteRessource("franas",1,10)) ;
        recetteCraft.put("fraise+pastèque", new RecetteRessource("fraistèque",1,10)) ;
        recetteCraft.put("pastèque+ananas", new RecetteRessource("pasnanas",1,10)) ;
        //Recette Usine

    }

    public RecetteRessource getRecetteMenu(String ressource1, String ressource2){
        String key1 = ressource1 +"+"+ ressource2 ;
        String key2 =ressource2 +"+"+ ressource1 ;

        if (recetteCraft.containsKey(key1)) {
            return recetteCraft.get(key1) ;
        } else if (recetteCraft.containsKey(key2)) {
            return recetteCraft.get(key2) ;
        }
        return null ;
    }


}
