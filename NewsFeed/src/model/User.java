package model;

import java.util.ArrayList;
import java.util.List;

public class User {
    private final String userID;
    private String username; // username can change; userID is permanent

    private boolean isRegistered;
    private List<String> followees;

    public User(String userID, String username) {
        this.userID = userID;
        this.username = username;
        this.isRegistered = true;
        followees = new ArrayList<>();
    }

    public String getUserID() {
        return userID;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public boolean isRegistered() {
        return isRegistered;
    }

    public void setRegistered(boolean isRegistered) {
        this.isRegistered = isRegistered;
    }

    public List<String> getFolloweeIDs() {
        return List.copyOf(followees);
    }

    public void addFollowee(String followeeID) {
        followees.add(followeeID);
    }
}
