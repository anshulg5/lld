package model;

public class Reply extends Message {
    private final String replyTo;

    public String getReplyTo() {
        return replyTo;
    }

    public Reply(String id, String createdByUserID, String content, String replyTo) {
        super(id, createdByUserID, content);
        this.replyTo = replyTo;
    }

}
