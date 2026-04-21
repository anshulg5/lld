package strategy;

import java.util.Comparator;
import java.util.List;

import model.Post;

public class MultiComparator implements Comparator<Post> {

    private List<Comparator<Post>> comparators;

    public MultiComparator(List<Comparator<Post>> comparators) {
        this.comparators = comparators;
    }

    @Override
    public int compare(Post o1, Post o2) {
        for (var comparator : comparators) {
            int compare = comparator.compare(o1, o2);
            if (compare != 0)
                return compare;
        }
        return 0;
    }

}
