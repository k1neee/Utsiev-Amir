import java.util.Scanner;

public class task3 {
    public static void main(String[] args) {
        String line = new Scanner(System.in).nextLine();
        System.out.println(line.replaceAll("[0-9]", "#"));
    }
}
