package dao;

import models.Entry;

import java.util.List;

public interface EntryDao {

    public void save(Entry entry);
    public Entry findById(int id);
    public void delete(Entry entry);
    public void update(Entry entry);
    public List<Entry> findAll();
    public List<Entry> findByUserId(int userId);
}
