/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package car_rental;

/**
 *
 * @author Alzah
 */
import java.util.Date;
class AccountManager {
    private ArrayList<User> users = new ArrayList<>();

    public boolean signup(User user) {
        for (User u : users) {
            if (u.getId().equals(user.getId())) {
                return false; // user exists
            }
        }
        users.add(user);
        return true;
    }

    public User login(String id, String password) {
        for (User u : users) {
            if (u.getId().equals(id) && u.getPassword().equals(password)) {
                return u; // success
            }
        }
        return null; // failed
    }

    public ArrayList<User> getUsers() {
        return users;
    }
}
