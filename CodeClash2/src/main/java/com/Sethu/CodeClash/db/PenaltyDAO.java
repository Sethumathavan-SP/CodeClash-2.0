package com.Sethu.CodeClash.db;

import com.Sethu.CodeClash.models.Match;
import com.Sethu.CodeClash.models.Penalty;
import com.Sethu.CodeClash.models.User;
import org.hibernate.Session;
import org.springframework.stereotype.Component;

@Component
public class PenaltyDAO {
    public Penalty getPenalty(String id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.find(Penalty.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void save(Penalty penalty) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            session.merge(penalty);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(Penalty penalty) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            session.merge(penalty);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(Penalty penalty) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            // penalty is detached (fetched in its own session), so merge it back first.
            session.remove(session.contains(penalty) ? penalty : session.merge(penalty));
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
