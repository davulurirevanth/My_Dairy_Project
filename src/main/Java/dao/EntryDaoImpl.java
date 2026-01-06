package dao;

import models.Entry;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional; // Import this

import java.util.List;

@Repository // Use Repository instead of Component
public class EntryDaoImpl implements EntryDao {

    @Autowired
    private SessionFactory sessionFactory;

    @Transactional
    public void save(Entry entry) {
        // 'persist' is the standard replacement for 'save' in Hibernate 6
        sessionFactory.getCurrentSession().persist(entry);
    }

    @Transactional
    public void update(Entry entry) {
        // 'merge' is the standard replacement for 'update'
        sessionFactory.getCurrentSession().merge(entry);
    }

    @Transactional
    public void delete(Entry entry) {
        // 'remove' is the standard replacement for 'delete'
        // Ideally, ensure the entity is attached before removing
        sessionFactory.getCurrentSession().remove(
                sessionFactory.getCurrentSession().contains(entry) ? entry : sessionFactory.getCurrentSession().merge(entry)
        );
    }

    // Changed parameter from 'Entry' to 'int' (or Long, depending on your ID type)
    @Transactional
    public Entry findById(int id) {
        return sessionFactory.getCurrentSession().get(Entry.class, id);
    }

    @Transactional
    public List<Entry> findAll() {
        return sessionFactory.getCurrentSession().createQuery("from Entry", Entry.class).list();
    }

    public List<Entry> findByUserId(int userId) {
        String hql = "FROM Entry E WHERE E.userId = :userId";
        List<Entry> entries = sessionFactory.getCurrentSession()
                .createQuery(hql, Entry.class)
                .setParameter("userId", userId)
                .list();
        return entries;
    }
}