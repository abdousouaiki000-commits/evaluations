package ma.projet.services;

import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.dao.IDao;
import ma.projet.util.Hibernate.Util;
import org.hibernate.Session;
import org.hibernate.Transaction;

import javax.persistence.criteria.*;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import javax.persistence.criteria.Join;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.Root;
import java.util.Date;
import java.util.List;

public class HommeService implements IDao<Homme> {

    @Override
    public Homme create(Homme o){
        Session session = Util.getFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(o);
        tx.commit();
        session.close();
        return null;
    }
    @Override
    public Homme update(Homme o){
        Session session = Util.getFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(o);
        tx.commit();
        session.close();
        return null;
    }
    @Override
    public boolean delete(Homme o){
        Session session = Util.getFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.delete(o);
        tx.commit();
        session.close();
        return true;
    }
    @Override
    public Homme findbyid(int id){
        Session session = Util.getFactory().openSession();
        Homme h = session.get(Homme.class,id);
        session.close();
        return h;
    }
    @Override
    public List<Homme> findall(){
        Session session = Util.getFactory().openSession();
        List<Homme> homme = session
                .createQuery("from Homme ",Homme.class)
                .list();
        session.close();
        return homme;
    }



    public Long nombreHommesQuatreFemmes(Date d1, Date d2) {

        Session session = Util.getFactory().openSession();

        CriteriaBuilder cb = session.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);

        Root<Mariage> mariage = cq.from(Mariage.class);
        Join<Mariage, Homme> homme = mariage.join("homme");

        cq.select(cb.countDistinct(homme))
                .where(cb.between(mariage.get("dateDebut"), d1, d2))
                .groupBy(homme)
                .having(cb.equal(cb.count(mariage), 4));

        List<Long> result = session.createQuery(cq).getResultList();

        session.close();

        return (long) result.size();
    }


    public void afficherMariagesHomme(int hommeId) {

        Session session = Util.getFactory().openSession();

        Homme homme = session.get(Homme.class, hommeId);

        System.out.println("Nom : " + homme.getNom());
        System.out.println("Mariages En Cours :");

        int i = 1;

        for (Mariage m : homme.getMariages()) {

            if (m.getDateFin() == null) {

                System.out.println(i + ". Femme : "
                        + m.getFemme().getNom()
                        + "   Date Début : "
                        + m.getDateDebut()
                        + "    Nbr Enfants : "
                        + m.getNombreEnfants());

                i++;
            }
        }

        System.out.println("\nMariages échoués :");

        i = 1;

        for (Mariage m : homme.getMariages()) {

            if (m.getDateFin() != null) {

                System.out.println(i + ". Femme : "
                        + m.getFemme().getNom()
                        + "   Date Début : "
                        + m.getDateDebut());

                System.out.println("Date Fin : "
                        + m.getDateFin()
                        + "    Nbr Enfants : "
                        + m.getNombreEnfants());

                i++;
            }
        }

        session.close();
    }
}
