package strategy;

import java.util.Comparator;

import model.Post;

public class CommentsCountComparator implements Comparator<Post> {

    private static Comparator<Post> instance;

    @Override
    public int compare(Post o1, Post o2) {
        return o1.getRepliesCount() - o2.getRepliesCount();
    }

    public static Comparator<Post> getInstance() {
        if (instance == null)
            instance = new CommentsCountComparator();
        return instance;
    }

}
