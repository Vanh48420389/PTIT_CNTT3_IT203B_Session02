@FunctionalInterface
interface Authenticatable {

    String getPassword();

    default boolean isAuthenticated() {
        String password = getPassword();
        return password != null && !password.isEmpty();
    }

    static String encrypt(String rawPassword) {
        if (rawPassword == null) return null;
        return "ENCRYPTED_" + new StringBuilder(rawPassword).reverse().toString();
    }
}

public class Bai3 {
    public static void main(String[] args) {

        Authenticatable user1 = () -> "mySecretPass123";
        Authenticatable user2 = () -> "";
        Authenticatable user3 = () -> null;

        System.out.println(user1.isAuthenticated());
        System.out.println(user2.isAuthenticated());
        System.out.println(user3.isAuthenticated());

        String rawPass = "admin2024";
        String encryptedPass = Authenticatable.encrypt(rawPass);

        System.out.println(rawPass);
        System.out.println(encryptedPass);
    }
}