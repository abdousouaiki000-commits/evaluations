package ma.projet.util.Hibernate;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Util {
    private  static final SessionFactory factory;
    static
    {
        try {

            factory = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .buildSessionFactory();
        }
        catch (Throwable ex){
            throw new ExceptionInInitializerError(ex);
        }
    }
    public static SessionFactory getSessionFactory() {
        return factory;}
}
