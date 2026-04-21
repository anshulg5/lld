import java.util.List;

import dao.PostDao;
import dao.UserDao;
import model.Message;
import model.Post;
import service.NewsFeedService;
import service.PostService;
import service.UserService;

public class App {
    public static void main(String[] args) throws Exception {
        UserDao ud = new UserDao();
        UserService us = new UserService(ud);
        PostService ps = new PostService(ud, new PostDao());
        NewsFeedService ns = new NewsFeedService(us, ps);

        us.registerUser("anshul");
        String id1 = us.authenticateUser("anshul");

        // us.followUser(id1, "anshul");
        System.out.println(us.getFolloweeIDs(id1));

        ps.addPost(id1, "hi, this is my first post");

        List<Post> posts = ns.getNewsFeed(id1);

        System.out.println(Json);

        System.out.println(us.getUserByID(id1));
    }
}
