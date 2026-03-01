package ma.projet.service;

import ma.projet.classes.EmployeTache;
import ma.projet.dao.IDao;
import ma.projet.util.Hibernate.Util;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.List;

public class EmployeTacheService implements IDao<EmployeTache> {
    private SessionFactory factory = Util.getSessionFactory();

    @Override
    public EmployeTache creat(EmployeTache o){
        Session session=factory.openSession();
        Transaction tx = session.beginTransaction();
        session.save(o);
        tx.commit();
        session.close();
        return null;
    }
    @Override
    public EmployeTache update(EmployeTache o){
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        session.update(o);
        tx.commit();
        session.close();
        return null;
    }
    @Override
    public boolean delete(EmployeTache o){
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        session.delete(o);
        tx.commit();
        session.close();
        return true;
    }
    @Override
    public EmployeTache findbyid(int id){
        Session session = factory.openSession();
        EmployeTache e = session.get(EmployeTache.class,id);
        session.close();
        return e;
    }
    @Override
  public   List<EmployeTache> findall(){
        Session session = factory.openSession();
        List<EmployeTache> employetache = session
                .createQuery("from EmployeTache ",EmployeTache.class)
                .list();
        session.close();
        return employetache;
    }

    public List<EmployeTache> findEntreDeuxDates(Date d1, Date d2) {

        Session session = factory.openSession();

        List<EmployeTache> list = session.createQuery(
                        "from EmployeTache et where et.dateDebutreelle between :d1 and :d2",
                        EmployeTache.class)
                .setParameter("d1", d1)
                .setParameter("d2", d2)
                .list();

        session.close();
        return list;
    }

    public List<EmployeTache> findByEmploye(int employeId) {

        Session session = factory.openSession();

        List<EmployeTache> list = session.createQuery(
                        "from EmployeTache et where et.employe.id = :id",
                        EmployeTache.class)
                .setParameter("id", employeId)
                .list();

        session.close();
        return list;
    }
}
