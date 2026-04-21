package strategy;

import java.util.Comparator;

import model.Post;

public class RecentComparator implements Comparator<Post> {

    private static Comparator<Post> instance;

    @Override
    public int compare(Post o1, Post o2) {
        return o1.getTimestamp().compareTo(o2.getTimestamp());
    }

    public static Comparator<Post> getInstance() {
        if (instance == null)
            instance = new CommentsCountComparator();
        return instance;
    }
}
