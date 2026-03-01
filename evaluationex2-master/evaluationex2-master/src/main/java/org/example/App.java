package org.example;

import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.service.ProjetService;
import ma.projet.service.TacheService;

import java.util.Date;
import java.util.List;

public class App {

    public static void main(String[] args) {

        ProjetService projetService = new ProjetService();
        TacheService tacheService = new TacheService();

        // ============================
        // 1️⃣ Création d’un projet
        // ============================

        Projet p = new Projet();
        p.setNom("Projet Test");
        p.setDateDebut(new Date());
        p.setDatefin(new Date());

        projetService.creat(p);

        System.out.println("Projet ajouté avec succès.");

        // ============================
        // 2️⃣ Création des tâches
        // ============================

        Tache t1 = new Tache();
        t1.setNom("Tache 1");
        t1.setDateDebut(new Date());
        t1.setDateFin(new Date());
        t1.setPrix(100);
        t1.setProjet(p);

        tacheService.creat(t1);

        Tache t2 = new Tache();
        t2.setNom("Tache 2");
        t2.setDateDebut(new Date());
        t2.setDateFin(new Date());
        t2.setPrix(250);
        t2.setProjet(p);

        tacheService.creat(t2);

        System.out.println("Taches ajoutées.");

        // ============================
        // 3️⃣ Afficher toutes les tâches
        // ============================

        List<Tache> all = tacheService.findall();

        System.out.println("Liste de toutes les tâches :");
        for (Tache t : all) {
            System.out.println(t.getId() + " - " + t.getNom() + " - " + t.getPrix());
        }

        // ============================
        // 4️⃣ Trouver par projet
        // ============================

        List<Tache> byProjet = tacheService.findByProjet(p.getId());

        System.out.println("Taches du projet :");
        for (Tache t : byProjet) {
            System.out.println(t.getNom());
        }

        // ============================
        // 5️⃣ Prix supérieur à 150
        // ============================

        List<Tache> cheres = tacheService.findPrixSuperieur(150);

        System.out.println("Taches avec prix > 150 :");
        for (Tache t : cheres) {
            System.out.println(t.getNom() + " - " + t.getPrix());
        }

        System.out.println("Test terminé avec succès.");
    }
}