import java.util.Scanner;

public class task12 {
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Введите 1 число");
		int a = scanner.nextInt();
		System.out.println("Введите 2 число");
		int b = scanner.nextInt();
		System.out.println(del(a,b));

	}

	public static long del(long a, long b) {
		while (b != 0) {
			long f = b;
			b = a % b;
			a = f;
		}
		return Math.abs(a);
	}
}