package strategy;

import java.util.Comparator;
import java.util.List;

import model.Post;

public class FolloweeComparator implements Comparator<Post> {

    private List<String> followeeIDs;

    public FolloweeComparator(List<String> followeeIDs) {
        this.followeeIDs = followeeIDs;
    }

    @Override
    public int compare(Post o1, Post o2) {
        return (followeeIDs.contains(o2.getCreatedByUserID()) ? 1 : 0) -
                (followeeIDs.contains(o1.getCreatedByUserID()) ? 1 : 0);
    }

}
