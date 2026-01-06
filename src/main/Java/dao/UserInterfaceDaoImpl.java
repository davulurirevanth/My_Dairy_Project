package dao;

import models.UserDetails;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository // Changed from @Component to @Repository for Exception Translation
public class UserInterfaceDaoImpl implements UserInterfaceDao {

    @Autowired
    private SessionFactory sessionFactory;

    @Transactional
    public void save(UserDetails user) {
        // Hibernate 6: Use persist() instead of save()
        sessionFactory.getCurrentSession().persist(user);
    }

    @Transactional
    public void update(UserDetails user) {
        // Hibernate 6: Use merge() instead of update()
        sessionFactory.getCurrentSession().merge(user);
    }

    @Transactional
    public void delete(UserDetails user) {
        // Hibernate 6: Use remove() instead of delete()
        // Ensure the object is attached before removing
        sessionFactory.getCurrentSession().remove(
                sessionFactory.getCurrentSession().contains(user) ? user : sessionFactory.getCurrentSession().merge(user)
        );
    }

    // FIXED LOGIC: Input should be the ID (e.g., int/String), not the whole Object
    @Transactional
    public UserDetails findById(int id) {
        // Note: Change 'int' to 'String' or 'Long' if your ID type is different
        return sessionFactory.getCurrentSession().get(UserDetails.class, id);
    }

    @Transactional
    public List<UserDetails> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("from UserDetails", UserDetails.class)
                .list();
    }
}