package Hibernate.Exercise1.Entity;

import Hibernate.Util.HibernetUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class ActorRepository {

    public void save(Actor actor) {
        try (Session session = HibernetUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            session.persist(actor);
            transaction.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void delete(Actor actor) {
        try (Session session = HibernetUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            session.remove(actor);
            transaction.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(Actor actor) {
        try (Session session = HibernetUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            session.merge(actor);
            transaction.commit();
        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    public List<Actor> findAll() {
        try (Session session = HibernetUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Actor").list();
        }
    }
}