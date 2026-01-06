package dao;

import models.UserDetails;

import java.util.List;

public interface UserInterfaceDao {
    public void save(UserDetails user);
    public UserDetails findById(int userId);
    public void delete(UserDetails userId);
    public void update(UserDetails user);
    public List<UserDetails> findAll();
}
