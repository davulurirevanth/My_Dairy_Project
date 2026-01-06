package business;

import dao.EntryDao;
import models.Entry;
import org.hibernate.Hibernate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.io.Serializable;
import java.util.List;

@Component
public class EntryBusinessImpl implements EntryBusiness {

    @Autowired
    private EntryDao entryDao;

    @Transactional
    public void save(Entry entry) {
        entryDao.save(entry);
    }

    @Override
    @Transactional
    public Entry findById(int id) {
        return entryDao.findById(id);
    }

    public void delete(Entry userId) {
        entryDao.delete(userId);
    }

    public void update(Entry entry) {
        entryDao.update(entry);
    }

    public List<Entry> findAll() {
        return entryDao.findAll();
    }

    @Transactional
    public List<Entry> findByUserId(int userId) {
        return entryDao.findByUserId(userId);
    }
    
}
