package dao;

import java.util.HashMap;
import java.util.Map;

import model.User;

public class UserDao {

    private final Map<String, User> mpId;
    private final Map<String, User> mpName;

    private static long AUTO_INCREMENT_ID = 1;

    public UserDao() {
        this.mpId = new HashMap<>();
        this.mpName = new HashMap<>();
    }

    public User getByName(String username) {
        return mpName.get(username);
    }

    public void addUser(String username) {
        if (mpName.containsKey(username))
            throw new IllegalStateException();
        String id = Long.toString(AUTO_INCREMENT_ID++);
        User user = new User(id, username);
        mpId.put(user.getUserID(), user);
        mpName.put(user.getUsername(), user);
    }

    public User getByID(String userID) {
        return mpId.get(userID);
    }

    public void addFollow(User follower, User followee) {
        follower.addFollowee(followee.getUserID());
        mpId.put(follower.getUserID(), follower);
        mpName.put(follower.getUsername(), follower);
    }
}
