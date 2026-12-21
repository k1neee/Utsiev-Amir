import java.util.Scanner;

public class task22 {
	public static void main (String[] args) {
		Scanner scanner = new Scanner (System.in);
		System.out.println("Введите число ");
		int a = scanner.nextInt();
		if (a < 0) {
		    System.out.println("Введите неотрицательное число");
		    return;
		}
		System.out.println(sum(a));
	}

	public static long sum(int a) {
		if (a <= 0) return 0;
		long half = a / 2;
		long evenSum = 2 * sum((int) half) + half * half;
		return a % 2 == 0 ? evenSum : evenSum + a;

	}
}