import java.util.HashSet;

public class Process {
    public static void main(String[] args) {
        User user1 = new User("Alice");
        User user2 = new User("Alice");


        var userSet = new HashSet<User>();
        userSet.add(user1);
        userSet.add(user2);

        System.out.println("User set size: " + userSet.size());
    }
}