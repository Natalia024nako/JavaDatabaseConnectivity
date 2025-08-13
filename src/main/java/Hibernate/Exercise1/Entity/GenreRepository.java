package Hibernate.Exercise1.Entity;

import Hibernate.Util.HibernetUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class GenreRepository {

    public void save(Genre genre){
        try(Session session = HibernetUtil.getSessionFactory().openSession()){
            Transaction transaction =  session.beginTransaction();
            session.persist(genre);
            transaction.commit();
        }catch(Exception e){
            e.printStackTrace();
        }
    }


    public void delete (Genre genre ){
        try(Session session = HibernetUtil.getSessionFactory().openSession()){
            Transaction transaction = session.beginTransaction();
            session.remove(genre);
            transaction.commit();
        }catch(Exception e ){
            e.printStackTrace();
        }
    }

    public void update (Genre genre){
        try(Session session = HibernetUtil.getSessionFactory().openSession()){
            Transaction transaction = session.beginTransaction();
            session.merge(genre);
            transaction.commit();
        }catch(Exception e){
            e.printStackTrace();

        }
    }

    public List<Genre> findAll(){
        try(Session session = HibernetUtil.getSessionFactory().openSession()){
            return session.createQuery("from Genre").list();
        }
    }
}








