# Projet-POO3

## Les éléments du jeu 
   -> Un joueur (CHAT)
   -> Une carte 
   -> Les ressources de bases (FRUITS): 
      1- POMME
      2- BANANE
      3- FRAISE
      4- PASTEQUE
      5- ANANAS
    -> Les ressources générées par les recettes (FRUITS MAGIQUES):
      1- BASTEQUE
      2- FRAISANE
      3- FRAISTEQUE
      4- FRANAS 
      5- PASNANAS
      6- PASPOMME
      7- POMANE
    -> Les machines : 
      1. Récolteuses : 
        1.1 DROPCOLLECTOR : pour récolter les POMME et les BANANE
        1.2 FRUITPICKER : pour récolter les FRAISE, les PASTEQUE et les ANANAS
      2. Usines : 
        2.1 COCKTAILMAKER
        2.2 FRUITMIXER
        2.3 JAMFACTORY
     
## Instruction pour lancer le jeu

### 1. Prérequis

- Ouvrir le terminal et accéder au projet jusqu'au répertoire "projet-poo3\"

### 2. Compilation

- Pour compiler le projet, saisir la commande suivante pour compiler les fichiers Java et générer les .class dans un dossier bin

**Sous Windows** 
```
javac -d .\game\bin\ -cp .\game\src\ressource\ .\game\src\main\*.java .\game\src\main\Modele\*.java .\game\src\main\Vue\*.java
```
**Sous MacOs/Linux** 
```
javac -d ./game/bin/ -cp ./game/src/ressource/ ./game/src/main/*.java ./game/src/main/Modele/*.java ./game/src/main/Vue/*.java
```

### 3. Exécution

- Copier le dossier ressource dans le répertoire bin   

**Sous Windows** 
```
Copy-Item -Path ".\game\src\ressource" -Destination ".\game\bin\" -Recurse
```
**Sous MacOs/Linux** 


```
cp -r ./game/src/ressource ./game/bin/
```

- Exécuter le programme 

**Sous Windows** 
```
java -cp .\game\bin\ main.Main
```
**Sous MacOs/Linux** 
```
java -cp ./game/bin/ main.Main 
```

## Tutoriel pour jouer
### 1. Menu Principal 
- Boutons disponibles : 
   -> "Continuer la partie" : continuer une partie sauvegardée
   -> "Jouer" : lancer une nouvelle partie
   -> "Paramètres" : accèder aux paramètres du jeu
   -> "Quitter" : quitter le jeu

### 2. Lancer une partie
- Cliquer sur le bouton "Jouer" et attendre la génération de la carte

### 3. Se déplacer
- Utiliser les les flèches du clavier pour déplacer le joueur sur la carte case par case (haut/bas/gauche/droite)

### 4. Barre de Navigation 
- Disponible sur l'écran de jeu, à gauche de la carte
- Boutons disponibles : 
    -> "Inventaire et Craft" : accéder à l'inventaire du joueur
    -> "Sauvegarder" : sauvegarder la partie
    -> "Retour" : revenir au Menu Principal

### 5.  Récupérer une ressource 
- Se placer à côté, notamment sur une case adjacente (nord, sud, est, ouest)
- Cliquer sur la case contenant la ressource

### 6. Marché
#### **Accéder au marché**
- Se placer à coté de la case du marché, notamment sur une case adjacente (est, ouest, sud)
- Cliquer sur la case contenant le marché 

#### **Interractions avec le marché**
- L'argent du joueur s'affiche en haut à gauche
- A gauche la section vente,pour vendre les ressources disponibles dans votre inventaire :
   -> les articles disponibles à la vente : 
      1)les ressources de base 
      2)les ressources générées par des recettes
   -> POUR VENDRE :
      - Se rendre sur l'écran du marché dans la section vente (à gauche)
      - Défiler et choisir l'article que vous souhaitez vendre
      - Cliquer sur "vendre"

- A droite la section achat:
   -> les articles disponibles à l'achat :
      1)les ressources de bases
      2)les ressources générées par des recettes 
      3)les machines avec une configuration aléatoire
    -> POUR ACHETER : 
      - Se rendre sur l'écran du marché dans la section achat (à droite)
      - Défiler et choisir l'article que vous souhaitez acheter
      - Cliquer sur bouton "Acheter"

### 7. Inventaire et recette de base
- Cliquer sur "Inventaire et Craft" à gauche dans la barre de navigation
- A gauche : l'inventaire des ressources récupérées et fabriquées 
- A droite : les recettes fabriquables avec les ressources de base, pour en fabriquer une cliquer sur "Créer"

### 8. Machine 

#### **Caractéristiques des machine**
- Les USINES: peuvent se placer sur n'importe quelle case libre de la carte 
      -> COCKTAILMAKER
      -> FRUITMIXER
      -> JAMFACTORY
- Les RÉCOLTEUSES : 
      -> DROPCOLLECTOR :ne peut se placer que sur une case adjacente d'une ressource de base qu'elle peut récolter (notamment POMME ou BANANE)
      -> FRUITPICKER :ne peut se placer que sur une case adjacente d'une ressource de base qu'elle peut récolter (notamment FRAISE, PASTEQUE ou ANANAS)

#### **Pour placer une machine**
- Depuis n'importe où sur la carte, cliquer sur une case libre
- Sélectionner "Ajouter une machine" pour afficher la liste des machines que l'on possède (machine achetées au marché)
- Passer la souris sur une machine pour avoir ses informations (si elle fabrique, récupère, quoi, combien de temps, configuration etc...)
- Cliquer sur la machine désirée pour la placer sur la case séléctionée 

### **Écran configuration des machines**
- Lorsqu'une machine est placée sur la carte, l'écran de configuration de la machine apparaît : 
    -> Selon le type de machine, il a des configuration
    -> Cliquer sur le bouton de votre choix
- Cliquer sur "Annuler" si vous souhaitez annuler la configuration

#### **Inventaire des machines**
- Se placer sur une case adjacente (nord,sud,ouest,est) de la case contenant la machine
- Cliquer sur la case de la machine 
- Cliquer sur "Fermer" pour fermer la fenêtre


### 9. Sauvegarde
- Cliquer sur le bouton "Sauvegarder" pour sauvegarder la partie en cours OU : 
  -> cliquer sur "retour" pour revenir au Menu Principal 
  -> cliquer sur "quitter" 
  -> cliquer sur "oui" pour la fenêtre "Souhaitez-vous sauvegarder cette partie avant de quitter"
- Bouton "Continuer une partie" dans le menu principal (bouton "Retour") disponible et pour toutes les prochaines fois où le jeu sera lancé

### 10. Paramètres 
- Cocher ou décocher le checkbox selon votre préférence
- Cliquer sur "Sauvegarder les paramètres" pour sauvegarder les changements 
- Cliquer sur "Retour" pour revenir au Menu Principal

