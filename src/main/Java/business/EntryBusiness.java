package business;

import models.Entry;
import java.util.List;

public interface EntryBusiness {
    public void save(Entry entry);
    public Entry findById(int id);
    public void delete(Entry entry);
    public void update(Entry entry);
    public List<Entry> findAll();
    public List<Entry> findByUserId(int userId);
}
