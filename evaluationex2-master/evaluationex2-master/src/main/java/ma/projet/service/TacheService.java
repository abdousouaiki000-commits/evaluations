package ma.projet.service;

import ma.projet.classes.Tache;
import ma.projet.dao.IDao;
import ma.projet.util.Hibernate.Util;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import javax.persistence.Entity;
import java.util.List;



public class TacheService implements IDao<Tache> {
    private SessionFactory factory = Util.getSessionFactory();

    @Override
    public Tache creat(Tache o){
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        session.save(o);
        tx.commit();
        session.close();
        return null;
    }
    @Override
    public Tache update(Tache o){
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        session.update(o);
        tx.commit();;
        session.close();
        return null;
    }
    @Override
    public boolean delete(Tache o){
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        session.delete(o);
        tx.commit();
        session.close();
        return true;
    }
    @Override
    public Tache findbyid(int id){
        Session session = factory.openSession();
        Tache t = session.get(Tache.class,id);
        session.close();
        return t;
    }
    @Override
    public List<Tache> findall(){
        Session session = factory.openSession();
        List<Tache> tache = session
                .createQuery("from Tache",Tache.class)
                .list();
        session.close();
        return tache;
    }

    public List<Tache> findByProjet(int projetId) {

        Session session = factory.openSession();

        List<Tache> taches = session.createQuery(
                        "from Tache t where t.prix = :id",
                        Tache.class)
                .setParameter("id", projetId)
                .list();

        session.close();
        return taches;
    }
    public List<Tache> findPrixSuperieur(double prix) {

        Session session = factory.openSession();

        List<Tache> taches = session
                .createNamedQuery("Tache.prixSuperieur", Tache.class)
                .setParameter("prix", prix)
                .list();

        session.close();
        return taches;
    }
}
