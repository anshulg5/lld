package model;

public class Post extends Message {

    public Post(String postID, String createdByUserID, String content) {
        super(postID, createdByUserID, content);
    }

    public int getScore() {
        return this.getCountUpvotes() - this.getCountDownvotes();
    }

    public int getRepliesCount() {
        return this.replies.size();
    }

}
