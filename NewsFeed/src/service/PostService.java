package service;

import java.util.List;

import dao.PostDao;
import dao.UserDao;
import exception.PostNotFoundException;
import exception.UserNotFoundException;
import model.Post;
import model.User;

public class PostService {
    private final UserDao userDB;
    private final PostDao postDB;

    public PostService(UserDao userDB, PostDao postDB) {
        this.userDB = userDB;
        this.postDB = postDB;
    }

    public List<Post> getAllPosts() {
        return postDB.getAllPosts();
    }

    public void addPost(String createdByUserID, String content) {
        checkUserExists(createdByUserID);
        postDB.addPost(createdByUserID, content);
    }

    public void addReply(String userID, String postID, String content) {
        checkPostExists(postID);
        postDB.addReply(userID, postID, content);
    }

    public void upvotePost(String postID) {
        checkPostExists(postID);
        postDB.upvotePost(postID);
    }

    private void checkPostExists(String postID) {
        Post post = postDB.getPost(postID);
        if (post == null)
            throw new PostNotFoundException("post with " + postID + "does not exist");
    }

    private void checkUserExists(String createdByUserID) {
        User user = userDB.getByID(createdByUserID);
        if (user == null)
            throw new UserNotFoundException("user with " + createdByUserID + " does not exist");
    }

}
