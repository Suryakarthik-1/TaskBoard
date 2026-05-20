package com.taskboard;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.util.List;

// Spring Bean: Spring creates this object and gives it to TaskServlet
public class TaskDAO {

    // SessionFactory connects Java to the database (created once, reused)
    private SessionFactory sf;

    public TaskDAO() {
        sf = new Configuration().configure().buildSessionFactory();
    }

    // INSERT into DB
    public void add(Task t) {
        Session s = sf.openSession();
        s.beginTransaction();
        s.save(t);
        s.getTransaction().commit();
        s.close();
    }

    // SELECT all rows
    public List<Task> getAll() {
        Session s = sf.openSession();
        List<Task> list = s.createQuery("FROM Task", Task.class).list();
        s.close();
        return list;
    }

    // SELECT one row by id
    public Task get(int id) {
        Session s = sf.openSession();
        Task t = s.get(Task.class, id);
        s.close();
        return t;
    }

    // UPDATE a row
    public void update(Task t) {
        Session s = sf.openSession();
        s.beginTransaction();
        s.update(t);
        s.getTransaction().commit();
        s.close();
    }

    // DELETE a row
    public void delete(int id) {
        Session s = sf.openSession();
        s.beginTransaction();
        Task t = s.get(Task.class, id);
        if (t != null) s.delete(t);
        s.getTransaction().commit();
        s.close();
    }
}
