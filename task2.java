import java.util.Scanner;
import java.util.regex.Pattern;

public class task2 {
    public static void main(String[] args) {
        String login = new Scanner(System.in).nextLine();
        Pattern allowed = Pattern.compile("[a-z][a-z0-9_]{2,11}");
        System.out.println(allowed.matcher(login).matches() ? "YES" : "NO");
    }
}
