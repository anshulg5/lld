package strategy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import model.Post;

public class DefaulPostComparatorFactory {
    public static Comparator<Post> getDefaultComparator(List<String> followeeIds) {
        List<Comparator<Post>> comparators = new ArrayList<>();
        comparators.add(new FolloweeComparator(followeeIds));
        comparators.add(CommentsCountComparator.getInstance());
        comparators.add(RecentComparator.getInstance());
        comparators.add(ScoreComparator.getInstance());
        return new MultiComparator(comparators);
    }
}
