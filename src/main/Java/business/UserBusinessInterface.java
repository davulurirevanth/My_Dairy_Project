package business;

import models.UserDetails;

import java.util.List;

public interface UserBusinessInterface {
    public void save(UserDetails user);
    public UserDetails findById(UserDetails userId);
    public void delete(UserDetails userId);
    public void update(UserDetails user);
    public List<UserDetails> findAll();
}
