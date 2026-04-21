package service;

import java.util.List;
import dao.UserDao;
import exception.UserNotFoundException;
import exception.UsernameAlreadyExistsException;
import model.User;

public class UserService {
    private final UserDao userDB;

    public UserService(UserDao userDB) {
        this.userDB = userDB;
    }

    public void registerUser(String username) {
        try {
            userDB.addUser(username);
        } catch (IllegalStateException e) {
            throw new UsernameAlreadyExistsException("please try another userame");
        }
    }

    public String authenticateUser(String username) {
        User user = userDB.getByName(username);
        if (user == null)
            throw new UserNotFoundException("please signup first");
        return user.getUserID();
    }

    public void followUser(String userID, String followeeUsername) {
        User follower = userDB.getByID(userID);
        if (follower == null)
            throw new UserNotFoundException("user id: " + userID + "does not exist. Please register first");
        User followee = userDB.getByName(followeeUsername);
        if (followee == null)
            throw new UserNotFoundException(followeeUsername + " does not exist");

        if (follower.getUserID() == followee.getUserID())
            throw new UnsupportedOperationException("can't follow self");
        userDB.addFollow(follower, followee);
    }

    public List<String> getFolloweeIDs(String userID) {
        User user = userDB.getByID(userID);
        if (user == null)
            throw new UserNotFoundException("please register first");
        return user.getFolloweeIDs();
    }

    public User getUserByID(String userID) {
        return userDB.getByID(userID);
    }

}
