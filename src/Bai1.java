import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

class User {
    private String username;
    private String role;

    public User(String username, String role) {
        this.username = username;
        this.role = role;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }

    @Override
    public String toString() {
        return "User{username='" + username + "', role='" + role + "'}";
    }
}

public class Bai1 {

    public static void main(String[] args) {


        Supplier<User> defaultUserSupplier = () -> new User("guest_user", "USER");
        User user1 = defaultUserSupplier.get();
        System.out.println("Đã tạo: " + user1);

        User user2 = new User("admin_super", "ADMIN");
        System.out.println("Đã tạo: " + user2);


        Predicate<User> isAdmin = user -> "ADMIN".equals(user.getRole());

        System.out.println(user1.getUsername() + " là Admin? " + isAdmin.test(user1));
        System.out.println(user2.getUsername() + " là Admin? " + isAdmin.test(user2));


        Function<User, String> getUsernameFunction = user -> user.getUsername();

        String name1 = getUsernameFunction.apply(user1);
        String name2 = getUsernameFunction.apply(user2);
        System.out.println("Username trích xuất từ user1: " + name1);
        System.out.println("Username trích xuất từ user2: " + name2);


        Consumer<User> printUserConsumer = user -> System.out.println("Chi tiết User: " + user.toString());

        printUserConsumer.accept(user1);
        printUserConsumer.accept(user2);
    }
}