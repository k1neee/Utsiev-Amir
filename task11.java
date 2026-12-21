import java.util.Scanner;

public class task11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите число");
        int base = scanner.nextInt();

        System.out.println("Введите степень");
        int exponent = scanner.nextInt();

        if (exponent < 0) {
            System.out.println("Введите неотрицательную целую степень");
            return;
        }
        try {
            System.out.println(task(base, exponent));
        } catch (ArithmeticException e) {
            System.out.println("Результат не помещается в long");
        }
    }

    public static long task(int base, int exponent) {
        if (exponent < 0) throw new IllegalArgumentException("Отрицательная степень");
        long res = 1;

        for (int i = 0; i < exponent; i++) {
            res = Math.multiplyExact(res, base);
        }

        return res;
    }
}