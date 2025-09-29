# Projet Client/Serveur – Application Graphique

**Projet académique** développé dans le cadre du cours d'Environnement graphique client/serveur. Cette application graphique client/serveur illustre la conception progressive d’une application complète, avec plusieurs pages interactives. Cette version contient le **tutoriel développé par moi-même**.

## Fonctionnalités principales

- **Interface graphique multi-pages** avec navigation intuitive
- **Communication client/serveur** pour échanges de données
- Tutoriel interactif développé de manière autonome  

## Stack Technique

- **Frontend / GUI** : JavaFX 
- **Backend / Serveur** : Java 17  
- **Communication réseau** : Sockets TCP  

## Objectifs pédagogiques

- Développement d’applications client/serveur  
- Conception et implémentation d’interfaces graphiques interactives  
- Travail collaboratif en équipe de 4  
- Application des concepts de tutoriel et expérimentation pratique

## Déploiement

1. Cloner le dépôt :  
```bash
git clone https://github.com/[username]/Projet-AppGraphique.git
````
2. Suivre les instructions pour compiler et lancer le serveur et les clients.

3. Tester la communication et le tutoriel interactif.


Commandes à effectuer pour lancer le jeu en mode client/serveur
````
$ sh gradlew puissance_quatre:serveur
$ sh gradlew puissance_quatre:clientAlice
$ sh gradlew puissance_quatre:clientBob
````
