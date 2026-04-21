package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public abstract class Message {
    private final String id;
    private final String createdByUserID;

    private String content;

    private int countUpvotes;
    private int countDownvotes;

    protected final List<Reply> replies;

    private final LocalDateTime timestamp;

    public Message(String id, String createdByUserID, String content) {
        this.id = id;
        this.createdByUserID = createdByUserID;
        this.content = content;
        this.timestamp = LocalDateTime.now();
        this.replies = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getCreatedByUserID() {
        return createdByUserID;
    }

    public String getContent() {
        return content;
    }

    public int getCountUpvotes() {
        return countUpvotes;
    }

    public int getCountDownvotes() {
        return countDownvotes;
    }

    public List<Reply> getReplies() {
        return replies;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void addReply(Reply reply) {
        replies.add(reply);
    }

    public void setCountUpvotes(int countUpvotes) {
        this.countUpvotes = countUpvotes;
    }

    public void setCountDownvotes(int countDownvotes) {
        this.countDownvotes = countDownvotes;
    }

}
