package dao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import model.Post;
import model.Reply;

public class PostDao {

    Map<String, Post> posts;
    // Map<String, Reply> replies;

    private static long AUTO_INCREMENT_ID = 1;

    public PostDao() {
        this.posts = new HashMap<>();
        // this.replies = new HashMap<>();
    }

    public List<Post> getAllPosts() {
        return List.copyOf(posts.values());
    }

    public void addPost(String createdByUserID, String content) {
        String id = Long.toString(AUTO_INCREMENT_ID++);
        Post post = new Post(id, createdByUserID, content);
        posts.put(id, post);
    }

    public void addReply(String userID, String postID, String content) {
        String id = Long.toString(AUTO_INCREMENT_ID++);
        Reply reply = new Reply(id, userID, content, postID);
        posts.get(postID).addReply(reply);
        // replies.put(id, reply);
    }

    public void upvotePost(String postID) {
        Post post = posts.get(postID);
        post.setCountUpvotes(post.getCountUpvotes());
    }

    public void downvotePost(String postID) {
        Post post = posts.get(postID);
        post.setCountDownvotes(post.getCountDownvotes());
    }

    public Post getPost(String postID) {
        return posts.get(postID);
    }

}
