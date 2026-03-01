Gestion de Projets – Application Java Hibernate
Description

Cette application est un projet académique développé en Java utilisant Hibernate comme framework ORM.
Elle permet de gérer :

Les employés

Les projets

Les tâches

L’affectation des employés aux tâches

L'application implémente une architecture en couches avec DAO et Service, et utilise MySQL comme base de données relationnelle.

Technologies Utilisées

Java 25

Hibernate ORM

JPA Annotations

MySQL

Maven

IntelliJ IDEA

JDBC

Architecture du Projet
(voir le screen dans le fichier docs)
Modèle de Données
1. Employe

id

nom

prenom

telephone

Relations :

Un employé peut avoir plusieurs projets

Un employé peut être affecté à plusieurs tâches

2. Projet

id

nom

dateDebut

dateFin

Relations :

Un projet est associé à un employé (chef de projet)

Un projet contient plusieurs tâches

3. Tache

id

nom

dateDebut

dateFin

prix

Relations :

Une tâche appartient à un projet

Une tâche peut être affectée à plusieurs employés via EmployeTache

Requête nommée :

@NamedQuery(
name = "Tache.prixSuperieur",
query = "from Tache t where t.prix > :prix"
)
4. EmployeTache

Table intermédiaire pour la relation ManyToMany entre Employe et Tache.

id

dateDebutReelle

dateFinReelle

Relations :

ManyToOne vers Employe

ManyToOne vers Tache

Fonctionnalités Implémentées
CRUD Complet

Pour chaque entité :

create

update

delete

findById

findAll

Méthodes Spécifiques
Dans TacheService

findByProjet(int projetId)
Récupère toutes les tâches d’un projet donné.

findPrixSuperieur(double prix)
Récupère toutes les tâches dont le prix est supérieur à une valeur donnée (requête nommée).

Dans EmployeTacheService

findEntreDeuxDates(Date d1, Date d2)
Liste des affectations entre deux dates.

findByEmploye(int employeId)
Liste des tâches affectées à un employé donné.

Configuration Hibernate

Fichier : hibernate.cfg.xml

Configuration :

Driver MySQL

URL de connexion

Username / Password

Dialect MySQL

show_sql activé

hbm2ddl.auto = update

Classe Util

Util.java

Responsable de la création du SessionFactory :

public class Util {
private static final SessionFactory sessionFactory =
new Configuration()
.configure("hibernate.cfg.xml")
.buildSessionFactory();

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
Exemple de Test (App.java)

Exemple de création et test des méthodes :

public static void main(String[] args) {

    TacheService service = new TacheService();

    Tache t = new Tache();
    t.setNom("Tache Test");
    t.setDateDebut(new Date());
    t.setDateFin(new Date());
    t.setPrix(150);

    service.create(t);

    List<Tache> result = service.findPrixSuperieur(100);

    result.forEach(task ->
        System.out.println(task.getNom() + " - " + task.getPrix())
    );
}
Base de Données

Type : Relationnelle
SGBD : MySQL

Tables générées automatiquement via Hibernate :

employe

projet

tache

employe_tache

Comment Exécuter le Projet

Créer une base de données MySQL.

Configurer les identifiants dans hibernate.cfg.xml.

Lancer le projet via la classe App.java.

Hibernate génère automatiquement les tables.

Points Techniques Importants

Utilisation des annotations JPA pour le mapping.

Utilisation de Session et Transaction Hibernate.

Implémentation générique de l’interface IDao.

Utilisation de requêtes HQL.

Utilisation de NamedQuery.

Architecture en couches (DAO / Service).

Auteur
abderrahmane souaiki

Projet académique réalisé dans le cadre d’un module Java / Hibernate.