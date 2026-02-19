package org.asquare.main;



import org.asquare.dao.UserDao;
import org.asquare.entity.User;

public class Main {
    public static void main(String[] args) {
        UserDao dao = new UserDao();

        // CREATE
        User s1 = new User("Aarav", "Computer Science", 3.8);
        dao.save(s1);

        // READ
        User s = dao.findById(s1.getId());
        System.out.println("Found: " + s.getName());

        // UPDATE
//        s.setGpa(3.9);
//        dao.update(s);

        // FETCH all using Criteria API
//        dao.fetchAll().forEach(u -> System.out.println(u));

        // DELETE
//        dao.delete(s);


        // CACHING
        // 1st Level Caching
//        dao.demonstrateFirstLevelCache(s.getId());


//        2nd Level Caching
//        dao.demonstrateSecondLevelCache();


//        2nd Level Caching using HazelCast
//        dao.demonstrateSecondLevelCacheUsingHazelCast();


//        2nd Level Caching using InfinSpan
        dao.demonstrateSecondLevelCacheUsingInfiniSpan();



        // Close EMF
//        UserDao.close();
    }
}

