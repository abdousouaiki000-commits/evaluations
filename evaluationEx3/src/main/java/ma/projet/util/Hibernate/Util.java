package ma.projet.util.Hibernate;

import org.hibernate.SessionFactory;

import org.hibernate.cfg.Configuration;

public class Util {
    private static final SessionFactory factory = new Configuration()
            .configure("hibernate.cfg.xml")
            .buildSessionFactory();

    public static SessionFactory getFactory(){
        return factory;
    }

}
