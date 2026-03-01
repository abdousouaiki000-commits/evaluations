package org.example;

import ma.projet.beans.*;
import ma.projet.services.*;
import ma.projet.util.Hibernate.Util;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.text.SimpleDateFormat;
import java.util.Date;

public class App {

    public static void main(String[] args) throws Exception {

        Session session = Util.getFactory().openSession();
        Transaction tx = session.beginTransaction();

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        // =========================
        // Création Hommes
        // =========================
        Homme h1 = new Homme();
        h1.setNom("SAFI SAID");

        session.save(h1);

        // =========================
        // Création Femmes
        // =========================
        Femme f1 = new Femme();
        f1.setNom("SALIMA RAMI");

        Femme f2 = new Femme();
        f2.setNom("AMAL ALI");

        Femme f3 = new Femme();
        f3.setNom("WAFA ALAOUI");

        Femme f4 = new Femme();
        f4.setNom("KARIMA ALAMI");

        session.save(f1);
        session.save(f2);
        session.save(f3);
        session.save(f4);

        // =========================
        // Création Mariages
        // =========================
        Mariage m1 = new Mariage();
        m1.setHomme(h1);
        m1.setFemme(f1);
        m1.setDateDebut(sdf.parse("03/09/1990"));
        m1.setNombreEnfants(4);

        Mariage m2 = new Mariage();
        m2.setHomme(h1);
        m2.setFemme(f2);
        m2.setDateDebut(sdf.parse("03/09/1995"));
        m2.setNombreEnfants(2);

        Mariage m3 = new Mariage();
        m3.setHomme(h1);
        m3.setFemme(f3);
        m3.setDateDebut(sdf.parse("04/11/2000"));
        m3.setNombreEnfants(3);

        Mariage m4 = new Mariage();
        m4.setHomme(h1);
        m4.setFemme(f4);
        m4.setDateDebut(sdf.parse("03/09/1989"));
        m4.setDateFin(sdf.parse("03/09/1990"));
        m4.setNombreEnfants(0);

        session.save(m1);
        session.save(m2);
        session.save(m3);
        session.save(m4);

        tx.commit();
        session.close();

        // =========================
        // TEST AFFICHAGE
        // =========================
        HommeService hommeService = new HommeService();
        hommeService.afficherMariagesHomme(h1.getId());

        // =========================
        // TEST Criteria
        // =========================
        Long nb = hommeService.nombreHommesQuatreFemmes(
                sdf.parse("01/01/1980"),
                sdf.parse("01/01/2020")
        );

        System.out.println("\nNombre d'hommes mariés à 4 femmes : " + nb);
    }
}