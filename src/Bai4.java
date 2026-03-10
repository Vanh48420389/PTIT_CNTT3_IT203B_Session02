import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

class User1 {
    private String username;

    public User1() {
        this.username = "default_user";
    }

    public User1(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}

public class Bai4 {
    public static void main(String[] args) {

        Supplier<User1> userFactory = User1::new;

        List<User1> users = Arrays.asList(
                new User1("admin"),
                new User1("manager"),
                userFactory.get()
        );

        users.stream()
                .map(User1::getUsername)
                .forEach(System.out::println);
    }
}