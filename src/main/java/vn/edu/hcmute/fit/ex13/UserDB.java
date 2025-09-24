package vn.edu.hcmute.fit.ex13;

import jakarta.persistence.*;
import java.util.List;

public class UserDB {

    public static void insert(User user) {
        EntityManager em = DBUtil.getEmFactory().createEntityManager();
        EntityTransaction trans = em.getTransaction();
        try {
            trans.begin();
            em.persist(user); // Hibernate sẽ tự sinh userid
            trans.commit();
        } catch (Exception e) {
            trans.rollback();
            System.out.println("Insert failed: " + e);
        } finally {
            em.close();
        }
    }


    public static User selectUser(String email) {
        EntityManager em = DBUtil.getEmFactory().createEntityManager();
        try {
            String qString = "SELECT u FROM User u WHERE u.email = :email";
            TypedQuery<User> q = em.createQuery(qString, User.class);
            q.setParameter("email", email);
            return q.getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }

    public static List<User> selectAllUsers() {
        EntityManager em = DBUtil.getEmFactory().createEntityManager();
        List<User> users = em.createQuery("SELECT u FROM User u", User.class).getResultList();
        em.close();
        return users;
    }

    public static void update(User user) {
        EntityManager em = DBUtil.getEmFactory().createEntityManager();
        EntityTransaction trans = em.getTransaction();
        try {
            trans.begin();
            em.merge(user);
            trans.commit();
        } catch (Exception e) {
            trans.rollback();
            System.out.println("Update failed: " + e);
        } finally {
            em.close();
        }
    }

    public static void delete(String email) {
        EntityManager em = DBUtil.getEmFactory().createEntityManager();
        EntityTransaction trans = em.getTransaction();

        try {
            String qString = "SELECT u FROM User u WHERE u.email = :email";
            TypedQuery<User> q = em.createQuery(qString, User.class);
            q.setParameter("email", email);
            User user = q.getSingleResult(); // ✅ tìm đúng user theo email

            trans.begin();
            em.remove(user); // ✅ xóa bằng entity đã truy được
            trans.commit();
        } catch (Exception e) {
            trans.rollback();
            System.out.println("Delete failed: " + e);
        } finally {
            em.close();
        }
    }
    public static boolean emailExists(String email) {
        return selectUser(email) != null;
    }
}