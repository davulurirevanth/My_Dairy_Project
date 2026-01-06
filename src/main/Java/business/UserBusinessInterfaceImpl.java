package business;

import dao.UserInterfaceDao;
import models.UserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserBusinessInterfaceImpl implements UserBusinessInterface {

    @Autowired
    private UserInterfaceDao userInterfaceDao;

    public UserInterfaceDao getUserInterface() {
        return userInterfaceDao;
    }

    public void setUserInterface(UserInterfaceDao userInterface) {
        this.userInterfaceDao = userInterface;
    }

    public void save(UserDetails user) {
        userInterfaceDao.save(user);
    }

    public UserDetails findById(UserDetails user) {
        List<UserDetails> allIds = userInterfaceDao.findAll();
        for (UserDetails u : allIds) {
            System.out.println("Checking user: " + u.getUsername());
            try {
                if (u.getUsername().equals(user.getUsername()) && u.getPassword().equals(user.getPassword())) {
                    System.out.println("User found: " + u.getUsername());
                    return u;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public void delete(UserDetails userId) {
        userInterfaceDao.delete(userId);
    }

    public void update(UserDetails userId){
        userInterfaceDao.update(userId);
        }

    public List<UserDetails> findAll() {
        return userInterfaceDao.findAll();
    }

}
