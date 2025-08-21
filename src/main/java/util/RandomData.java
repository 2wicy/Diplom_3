package util;
import java.util.UUID;
public class RandomData {
    public static String email() { return "auto_" + UUID.randomUUID().toString().substring(0, 8) + "@example.com"; }
    public static String name() { return "Auto" + UUID.randomUUID().toString().substring(0, 5); }
    public static String password() { return "Pwd" + UUID.randomUUID().toString().substring(0, 6); }
}
