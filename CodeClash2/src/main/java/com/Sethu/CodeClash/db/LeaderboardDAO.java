package com.Sethu.CodeClash.db;

import com.Sethu.CodeClash.models.Leaderboard;
import com.Sethu.CodeClash.models.User;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class LeaderboardDAO {

    public Leaderboard findByUserId(String userId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Leaderboard> query = session.createQuery(
                    "FROM Leaderboard l WHERE l.user.id = :userId", Leaderboard.class);
            query.setParameter("userId", userId);
            // Limit to 1 so a (legacy) duplicate row doesn't make uniqueResult() throw
            // and get swallowed as null — which previously caused getOrCreate() to
            // insert yet another duplicate (the 34-row loop).
            return query.setMaxResults(1).uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Leaderboard> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Leaderboard l JOIN FETCH l.user ORDER BY l.rating DESC", Leaderboard.class).list();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public long countHigherRated(double rating) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery(
                    "SELECT COUNT(DISTINCT l.user.id) FROM Leaderboard l WHERE l.rating > :rating", Long.class);
            query.setParameter("rating", rating);
            return query.uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public void save(Leaderboard leaderboard) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            session.merge(leaderboard);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(Leaderboard leaderboard) {
        save(leaderboard);
    }
}
