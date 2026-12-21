import java.math.BigInteger;
import java.util.Scanner;

public class Башня {
    static BigInteger routes(int n, BigInteger[] saved) {
        if (n < 2) return BigInteger.ONE;
        if (n == 2) return BigInteger.TWO;
        // В начале возможен шаг 1 или пара шагов 2, 1.
        if (saved[n] == null) {
            saved[n] = routes(n - 1, saved).add(routes(n - 3, saved));
        }
        return saved[n];
    }

    public static void main(String[] args) {
        int n = new Scanner(System.in).nextInt();
        if (n < 0) throw new IllegalArgumentException("Введите число ступеней от нуля");
        System.out.println(routes(n, new BigInteger[n + 1]));
    }
}
