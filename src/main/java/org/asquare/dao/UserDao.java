package org.asquare.dao;


import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.asquare.entity.User;

import jakarta.persistence.*;
import java.util.List;

public class UserDao {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("UserPU");

    // CREATE
    public void save(User user) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.persist(user);
        tx.commit();
        em.close();
    }

    // READ by ID
    public User findById(Long id) {
        EntityManager em = emf.createEntityManager();
        User user = em.find(User.class, id);
        em.close();
        return user;
    }

    // UPDATE
    public void update(User user) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.merge(user);
        tx.commit();
        em.close();
    }

    // DELETE
    public void delete(User user) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        User toDelete = em.contains(user) ? user : em.merge(user);
        em.remove(toDelete);
        tx.commit();
        em.close();
    }

    // FETCH ALL using Criteria API
    public List<User> fetchAll() {
        EntityManager em = emf.createEntityManager();

        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<User> cq = cb.createQuery(User.class);
        Root<User> root = cq.from(User.class);
        cq.select(root);

        List<User> result = em.createQuery(cq).getResultList();
        em.close();
        return result;
    }

    public void demonstrateFirstLevelCache(Long id) {

        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        System.out.println("---- First Fetch ----");
        User s1 = em.find(User.class, id);

        System.out.println("---- Second Fetch ----");
        User s2 = em.find(User.class, id);

        System.out.println("Same object? " + (s1 == s2));

        tx.commit();
        em.close();
    }

    public void demonstrateSecondLevelCache() {

        System.out.println("----2nd LEVEL CACHING-------");
        EntityManager em2 = emf.createEntityManager();
        EntityTransaction entityTransaction = em2.getTransaction();
        entityTransaction.begin();
        User user = em2.find(User.class, 1);
        System.out.println(user);
        entityTransaction.commit();
        em2.close();
    }


    //        2nd Level Caching using HazelCast
    public void demonstrateSecondLevelCacheUsingHazelCast() {

        System.out.println("---- FIRST ENTITY MANAGER ----");
        EntityManager em1 = emf.createEntityManager();
        em1.getTransaction().begin();

        User u1 = em1.find(User.class, 1L);

        em1.getTransaction().commit();
        em1.close();


        System.out.println("---- SECOND ENTITY MANAGER ----");
        EntityManager em2 = emf.createEntityManager();
        em2.getTransaction().begin();

        User u2 = em2.find(User.class, 1L);

        em2.getTransaction().commit();
        em2.close();
    }


    //        2nd Level Caching using InfinSpan
    public void demonstrateSecondLevelCacheUsingInfiniSpan() {

        System.out.println("---- FIRST EM ----");
        EntityManager em1 = emf.createEntityManager();
        em1.getTransaction().begin();

        User u1 = em1.find(User.class, 1L);
        System.out.println(u1);

        em1.getTransaction().commit();
        em1.close();


        System.out.println("---- SECOND EM ----");
        EntityManager em2 = emf.createEntityManager();
        em2.getTransaction().begin();

        User u2 = em2.find(User.class, 1L);
        System.out.println(u2);

        em2.getTransaction().commit();
        em2.close();
    }




    // Close EntityManagerFactory at the end
    public static void close() {
        emf.close();
    }
}
