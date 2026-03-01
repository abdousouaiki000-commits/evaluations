package ma.projet.dao;

import java.util.List;

public interface IDao<T> {
    T creat(T o);
    T update(T o);
    boolean delete(T o);
    T findbyid(int id);
    List<T> findall();
}
