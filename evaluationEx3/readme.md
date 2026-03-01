# Gestion des Mariages - Hibernate & MySQL

## Description

Ce projet est une application Java développée avec Hibernate et MySQL permettant la gestion des mariages entre hommes et femmes.

L'application permet :

- La gestion des entités Homme, Femme et Mariage
- L’exécution de requêtes nommées (JPQL et Native SQL)
- L’utilisation de l’API Criteria
- L’affichage détaillé des mariages d’un homme

Ce projet a été réalisé dans le cadre d’un exercice d’évaluation portant sur Hibernate et les requêtes avancées.

---

## Technologies utilisées

- Java 8
- Hibernate ORM
- MySQL
- Maven
- IntelliJ IDEA / NetBeans
- JPA (javax.persistence)

---

## Architecture du projet(voir docs)

---

## Modèle conceptuel

### Entités principales

### Personne (classe mère)
- id
- nom
- prénom

### Homme
- Hérite de Personne
- Relation OneToMany avec Mariage

### Femme
- Hérite de Personne
- Relation OneToMany avec Mariage

### Mariage
- id
- dateDebut
- dateFin
- nombreEnfants
- ManyToOne Homme
- ManyToOne Femme

---

## Configuration Hibernate

Le fichier `hibernate.cfg.xml` contient :

- Configuration de la connexion MySQL
- Mapping des entités
- Paramètres Hibernate (dialect, show_sql, etc.)

---

## Fonctionnalités Implémentées

### 1. Requête Native Nommée

Retourne le nombre d’enfants d’une femme entre deux dates.

Utilisation :
```java
nombreEnfantsEntreDeuxDates(int femmeId, Date d1, Date d2)
2. Requête Nommée (JPQL)

Retourne les femmes mariées au moins deux fois.

Utilisation :

femmesMarieesDeuxFois()
3. Criteria API

Retourne le nombre d’hommes mariés à quatre femmes entre deux dates.

Utilisation :

nombreHommesQuatreFemmes(Date d1, Date d2)
4. Affichage détaillé des mariages d’un homme

Affiche :

Nom de l’homme

Mariages en cours

Mariages échoués

Nombre d’enfants

Dates

Exemple d’affichage :

Nom : SAFI SAID

Mariages En Cours :
1. Femme : SALIMA RAMI   Date Début : 03/09/1990    Nbr Enfants : 4
2. Femme : AMAL ALI      Date Début : 03/09/1995    Nbr Enfants : 2
3. Femme : WAFA ALAOUI   Date Début : 04/11/2000    Nbr Enfants : 3

Mariages échoués :
1. Femme : KARIMA ALAMI  Date Début : 03/09/1989
Date Fin : 03/09/1990    Nbr Enfants : 0
Base de données
Création de la base
CREATE DATABASE gestion_mariage;

La base est générée automatiquement par Hibernate si configurée avec :

hibernate.hbm2ddl.auto = update
Lancer le projet

Cloner le projet

Configurer la base MySQL

Modifier les identifiants dans hibernate.cfg.xml

Exécuter la classe App.java

Points Techniques Importants

Utilisation de SessionFactory Singleton

Séparation DAO / Service

Mapping OneToMany / ManyToOne

Utilisation de NamedQuery

Utilisation de NamedNativeQuery

Utilisation de CriteriaBuilder

Structure des relations

Un Homme peut avoir plusieurs Mariages

Une Femme peut avoir plusieurs Mariages

Un Mariage appartient à un seul Homme et une seule Femme

Auteur

Projet réalisé par :
Abderrahmane Souaiki

Objectif pédagogique

Ce projet permet de maîtriser :

Les annotations JPA

Les relations entre entités

Les requêtes JPQL

Les requêtes natives

L’API Criteria

La gestion des transactions Hibernate
