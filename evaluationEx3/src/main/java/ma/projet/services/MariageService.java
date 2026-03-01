package ma.projet.services;

import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.dao.IDao;
import ma.projet.util.Hibernate.Util;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class MariageService implements IDao<Mariage> {

    @Override
    public Mariage create(Mariage o){
        Session session = Util.getFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(o);
        tx.commit();
        session.close();
        return null;
    }
    @Override
    public Mariage update(Mariage o){
        Session session = Util.getFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(o);
        tx.commit();
        session.close();
        return null;
    }
    @Override
    public boolean delete(Mariage o){
        Session session = Util.getFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.delete(o);
        tx.commit();
        session.close();
        return true;
    }
    @Override
    public Mariage findbyid(int id){
        Session session = Util.getFactory().openSession();
        Mariage m = session.get(Mariage.class,id);
        session.close();
        return m;
    }
    @Override
    public List<Mariage> findall(){
        Session session = Util.getFactory().openSession();
        List<Mariage> mariages = session
                .createQuery("from Mariage ",Mariage.class)
                .list();
        session.close();
        return mariages;
    }

}
