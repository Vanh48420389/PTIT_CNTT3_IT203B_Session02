class User2 {
    private String username;

    public User2(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}

@FunctionalInterface
interface UserProcessor {
    String process(User2 u);
}

class UserUtils {
    public static String convertToUpperCase(User2 u) {
        if (u == null || u.getUsername() == null) {
            return "";
        }
        return u.getUsername().toUpperCase();
    }
}

public class Bai6 {
    public static void main(String[] args) {
        User2 user = new User2("john_doe");

        UserProcessor processor = UserUtils::convertToUpperCase;

        String result = processor.process(user);
        System.out.println(result);
    }
}