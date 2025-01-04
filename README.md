# Projet-POO3



## Instruction pour lancer le jeu

### 1. Prérequis

- Ouvrir le terminal et accéder au projet jusqu'au répertoire "projet-poo3\"

### 2. Compilation

- Pour compiler le projet, saisir la commande suivante pour compiler les fichiers Java et générer les .class dans un dossier bin

```
javac -d .\game\bin\ -cp .\game\src\ressource\ .\game\src\main\*.java .\game\src\main\Modele\*.java .\game\src\main\Vue\*.java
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

```
java -cp .\game\bin\ main.Main
```

## Tutoriel pour jouer

### 1. Lancer une partie
- Cliquer sur le bouton "Jouer" et attendre la génération de la carte

### 2. Se déplacer
- Utiliser les les flèches du clavier pour déplacer le joueur sur la carte
### 3. Récupérer une ressource 
- Se placer à côté (nord, sud, est, ouest)
- Cliquer sur la case contenant la ressource

### 4. Marché
#### **Accéder au marché**
- Se placer à côté (est, ouest, sud)
- Cliquer sur la case contenant le marché
#### **Interractions avec le marché**
- A gauche le menu pour vendre les ressources disponibles dans votre inventaire
- A droite je sais plus ce qu'il y a  
A complétez

### 5. Inventaire et recette de base
- Cliquer sur "Inventaire et Craft" à gauche dans la barre de navigation
- A gauche : l'inventaire des ressources récupérées et fabriquées 
- A droite : les recettes fabriquables avec les ressources de base, pour en fabriquer une cliquer sur "Créer"

### 6. Machine 

#### **Pour placer une machine**
- Depuis n'importe où sur la carte, cliquer sur une case libre
- Sélectionner "Ajouter une machine" pour afficher la liste des machines achetées au marché
- Passer la souris sur une machine pour avoir ses informations (si elle fabrique, récupère, quoi, combien de temps, configuration etc...)
- Cliquer sur la machine désirée pour la placer sur la case séléctionée
#### **Caractéristiques des machine**
A compléter

### 7. Sauvegarde
- Cliquer sur le bouton "Sauvegarder" pour sauvegarder la partie en cours
- Bouton "Continuer une partie" dans le menu principal (bouton "Retour") disponible et pour toutes les prochaines fois où le jeu sera lancé