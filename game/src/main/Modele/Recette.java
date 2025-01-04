package main.Modele;

import java.util.HashMap;
import java.util.Set;

public class Recette {
    private HashMap<String, RecetteRessource> recetteCraft = new HashMap<>() ;
    
    public Recette(){
        //Recette craft
        recetteCraft.put("pomme+pasteque", new RecetteRessource("paspomme", 1, 10, new String[]{"pomme", "pasteque"}));
        recetteCraft.put("pomme+banane", new RecetteRessource("pomane", 1, 10, new String[]{"pomme", "banane"}));
        recetteCraft.put("banane+fraise", new RecetteRessource("fraisane", 1, 10, new String[]{"banane", "fraise"}));
        recetteCraft.put("banane+pasteque", new RecetteRessource("basteque", 1, 10, new String[]{"banane", "pasteque"}));
        recetteCraft.put("fraise+ananas", new RecetteRessource("franas", 1, 10, new String[]{"fraise", "ananas"}));
        recetteCraft.put("fraise+pasteque", new RecetteRessource("fraisteque", 1, 10, new String[]{"fraise", "pasteque"}));
        recetteCraft.put("pasteque+ananas", new RecetteRessource("pasnanas", 1, 10, new String[]{"pasteque", "ananas"}));
        //Recette Usine

    }

    public RecetteRessource getRecetteMenu(String ressource1, String ressource2){
        String key1 = ressource1 +"+"+ ressource2 ;
        String key2 = ressource2 +"+"+ ressource1 ;

        if (recetteCraft.containsKey(key1)) {
            return recetteCraft.get(key1) ;
        } else if (recetteCraft.containsKey(key2)) {
            return recetteCraft.get(key2) ;
        }
        return null ;
    }

    public Set<String> getRecetteKeys() {
        return recetteCraft.keySet();
    }



}
