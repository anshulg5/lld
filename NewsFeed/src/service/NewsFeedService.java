package service;

import java.util.ArrayList;
import java.util.List;

import model.Post;
import model.User;
import strategy.DefaulPostComparatorFactory;

public class NewsFeedService {
    private final UserService userService;
    private final PostService postService;

    public NewsFeedService(UserService userService, PostService postService) {
        this.userService = userService;
        this.postService = postService;
    }

    public List<Post> getNewsFeed(String userID) {
        User user = userService.getUserByID(userID);
        List<String> followees = user.getFolloweeIDs();

        List<Post> posts = new ArrayList<>(postService.getAllPosts());
        posts.sort(DefaulPostComparatorFactory.getDefaultComparator(followees));

        return posts;
    }
}
