package Hibernate.Exercise1.Entity;

import Hibernate.Util.HibernetUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class MovieRepository {
    public void save(Movie movie){
        try(Session session = HibernetUtil.getSessionFactory().openSession()){
            Transaction transaction =  session.beginTransaction();
            session.persist(movie);
            transaction.commit();
        }catch(Exception e){
            e.printStackTrace();
        }
    }


    public void delete (Movie movie){
        try(Session session = HibernetUtil.getSessionFactory().openSession()){
            Transaction transaction = session.beginTransaction();
            session.remove(movie);
            transaction.commit();
        }catch(Exception e ){
            e.printStackTrace();
        }
    }

    public void update (Movie movie){
        try(Session session = HibernetUtil.getSessionFactory().openSession()){
            Transaction transaction = session.beginTransaction();
            session.merge(movie);
            transaction.commit();
        }catch(Exception e){
            e.printStackTrace();

        }
    }

    public List<Movie> findAll(){
        try(Session session = HibernetUtil.getSessionFactory().openSession()){
            return session.createQuery("from Movie").list();
        }
    }
}
