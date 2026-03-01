package ma.projet.service;

import ma.projet.classes.Employe;
import ma.projet.dao.IDao;
import ma.projet.util.Hibernate.Util;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class EmployeService implements IDao<Employe> {

   private SessionFactory factory = Util.getSessionFactory();
    @Override
   public Employe creat(Employe o){
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        session.save(o);
        tx.commit();
        session.close();
        return null;
    }
    @Override
    public Employe update(Employe o){
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        session.update(o);
        tx.commit();
        session.close();
        return null;
    }
    @Override
    public boolean delete(Employe o){
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        session.delete(o);
        tx.commit();
        session.close();
        return true;
    }
    public Employe findbyid(int id){
        Session session = factory.openSession();
        Employe e = session.get(Employe.class,id);
        session.close();
        return e;
    }
    @Override
    public List<Employe> findall(){
        Session session = factory.openSession();
        List<Employe> employe = session
                .createQuery("from Employe ",Employe.class)
                .list();
        session.close();
        return employe;
    }

}
