package main.Modele;

import java.util.HashMap;
import java.util.Set;

import main.Vue.EcranInvRessourceCraft;
import main.Modele.*;

public class Recette {
    private HashMap<String, RecetteRessource> recetteCraft = new HashMap<>() ;
    
    public Recette(EcranInvRessourceCraft ecran){
        //Recette craft
        recetteCraft.put("pomme+pasteque", new RecetteRessource("paspomme", 1, 10, new String[]{"pomme", "pasteque"}));
        recetteCraft.put("pomme+banane", new RecetteRessource("pomane", 1, 10, new String[]{"pomme", "banane"}));
        recetteCraft.put("banane+fraise", new RecetteRessource("fraisane", 1, 10, new String[]{"banane", "fraise"}));
        recetteCraft.put("banane+pasteque", new RecetteRessource("basteque", 1, 10, new String[]{"banane", "pasteque"}));
        recetteCraft.put("fraise+ananas", new RecetteRessource("franas", 1, 10, new String[]{"fraise", "ananas"}));
        recetteCraft.put("fraise+pasteque", new RecetteRessource("fraisteque", 1, 10, new String[]{"fraise", "pasteque"}));
        recetteCraft.put("pasteque+ananas", new RecetteRessource("pasnanas", 1, 10, new String[]{"pasteque", "ananas"}));
    }

    public Recette(Machine.Usine machine){
        if (machine instanceof FruitMixer) {
            recetteCraft.put("fraisteque+franas", new RecetteRessource("jusfruits", 1, 10, new String[]{"fraisteque", "franas"})); 
            recetteCraft.put("pomane+fraisane", new RecetteRessource("jusfruits", 1, 10, new String[]{"pomane", "fraisane"}));   
            recetteCraft.put("pasnanas+fraisteque", new RecetteRessource("smoothie", 1, 10, new String[]{"pasnanas", "fraisteque"})); 
            recetteCraft.put("basteque+paspomme", new RecetteRessource("smoothie", 1, 10, new String[]{"basteque", "paspomme"}));    
            recetteCraft.put("franas+fraisane", new RecetteRessource("saladefruits", 1, 10, new String[]{"franas", "fraisane"}));   
            recetteCraft.put("pomane+pasnanas", new RecetteRessource("saladefruits", 1, 10, new String[]{"pomane", "pasnanas"})); 
        }
        if (machine instanceof JamFactory) {
            recetteCraft.put("pomane+fraisteque", new RecetteRessource("confituremagique", 1, 10, new String[]{"pomane", "fraisteque"}));
            recetteCraft.put("fraisane+basteque", new RecetteRessource("confituremagique", 1, 10, new String[]{"fraisane", "basteque"}));
            recetteCraft.put("basteque+pasnanas", new RecetteRessource("confituremagique", 1, 10, new String[]{"basteque", "pasnanas"}));
            recetteCraft.put("franas+paspomme", new RecetteRessource("confituremagique", 1, 10, new String[]{"franas", "paspomme"}));
            recetteCraft.put("fraisteque+pasnanas", new RecetteRessource("confituremagique", 1, 10, new String[]{"fraisteque", "pasnanas"}));
            recetteCraft.put("pomane+paspomme", new RecetteRessource("confituremagique", 1, 10, new String[]{"pomane", "paspomme"}));            
        }
        if (machine instanceof CocktailMaker) {
            recetteCraft.put("pomme+ananas", new RecetteRessource("sweetcocktail", 1, 10, new String[]{"pomme", "ananas"})); 
            recetteCraft.put("pasteque+saladefruits", new RecetteRessource("sweetcocktail", 1, 10, new String[]{"pasteque", "saladefruits"})); 
            recetteCraft.put("banane+smoothie", new RecetteRessource("suspiciouscocktail", 1, 10, new String[]{"banane", "smoothie"})); 
            recetteCraft.put("jusfruits+fraisane", new RecetteRessource("suspiciouscocktail", 1, 10, new String[]{"jusfruits", "fraisane"})); 
            recetteCraft.put("fraisteque+pasnanas", new RecetteRessource("spicycocktail", 1, 10, new String[]{"fraisteque", "pasnanas"})); 
            recetteCraft.put("pomane+basteque", new RecetteRessource("spicycocktail", 1, 10, new String[]{"pomane", "basteque"})); 
        }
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
