package ma.projet.services;

import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.dao.IDao;
import ma.projet.util.Hibernate.Util;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Date;
import java.util.List;



public class FemmeService implements IDao<Femme> {

    @Override
    public Femme create(Femme o){
        Session session = Util.getFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(o);
        tx.commit();
        session.close();
        return null;
    }
    @Override
    public Femme update(Femme o){
        Session session = Util.getFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(o);
        tx.commit();
        session.close();
        return null;
    }
    @Override
    public boolean delete(Femme o){
        Session session = Util.getFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.delete(o);
        tx.commit();
        session.close();
        return true;
    }
    @Override
    public Femme findbyid(int id){
        Session session = Util.getFactory().openSession();
        Femme f = session.get(Femme.class,id);
        session.close();
        return f;
    }
    @Override
    public List<Femme> findall(){
        Session session = Util.getFactory().openSession();
        List<Femme> femme = session
                .createQuery("from Femme",Femme.class)
                .list();
        session.close();
        return femme;
    }

    // 2️⃣ Femmes mariées au moins deux fois (NamedQuery)
    public List<Femme> femmesMarieesDeuxFois() {

        Session session = Util.getFactory().openSession();

        List<Femme> femmes = session
                .createNamedQuery("Femme.marieeDeuxFois", Femme.class)
                .getResultList();

        session.close();

        return femmes;
    }


    public int nombreEnfantsEntreDeuxDates(int femmeId, Date d1, Date d2) {

        Session session = Util.getFactory().openSession();

        Number result = (Number) session
                .createNamedQuery("Mariage.nombreEnfantsFemme")
                .setParameter("fid", femmeId)
                .setParameter("d1", d1)
                .setParameter("d2", d2)
                .getSingleResult();

        session.close();

        return result != null ? result.intValue() : 0;
    }


}
