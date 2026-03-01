package ma.projet.service;

import ma.projet.classes.Projet;
import ma.projet.dao.IDao;
import ma.projet.util.Hibernate.Util;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import org.hibernate.cfg.Configuration;
import java.util.List;



public class ProjetService implements IDao<Projet> {
    private SessionFactory factory = Util.getSessionFactory();    @Override
    public Projet creat(Projet o){
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        session.save(o);
        tx.commit();
        session.close();
        return null;
    }
    @Override
    public Projet update(Projet o){
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        session.update(o);
        session.close();
        return null;
    }
    @Override
    public boolean delete(Projet o){
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        session.delete(o);
        tx.commit();
        session.close();
        return true;
    }
    @Override
    public Projet findbyid(int id){
        Session session = factory.openSession();
        Projet p = session.get(Projet.class,id);
        session.close();
        return p;
    }
    @Override
    public List<Projet> findall(){
        Session session = factory.openSession();
        List<Projet> projet = session
                .createQuery("from Projet",Projet.class)
                .list();
        return projet;
    }
}
