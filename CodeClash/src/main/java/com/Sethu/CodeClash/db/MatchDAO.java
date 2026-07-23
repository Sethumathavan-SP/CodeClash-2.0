package com.Sethu.CodeClash.db;

import com.Sethu.CodeClash.models.Match;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MatchDAO {

    public Match findById(String id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.find(Match.class, Long.valueOf(id));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /** The user's currently ACTIVE match (either side), or null if none. */
    public Match findActiveByUser(String userId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Match> query = session.createQuery(
                    "FROM Match m WHERE m.status = 'ACTIVE' AND (m.user1.id = :uid OR m.user2.id = :uid)",
                    Match.class);
            query.setParameter("uid", userId);
            query.setMaxResults(1);
            return query.uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void save(Match match) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            Match merged = (Match) session.merge(match);
            session.getTransaction().commit();
            // merge() returns a managed copy with the generated id; copy it back so
            // callers reading match.getId() (e.g. the match-found payload) get the real id.
            match.setId(merged.getId());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(Match match) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            session.merge(match);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(Match match) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            session.remove(match);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

