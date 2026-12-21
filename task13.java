import java.util.Scanner;

public class task13 {
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Введите 1 число");
		int a = scanner.nextInt();
		System.out.println("Введите 2 число");
		int b = scanner.nextInt();
		System.out.println(nok(a,b));

	}

	public static long del(long a, long b) {
		while (b != 0) {
			long f = b;
			b = a % b;
			a = f;
		}
		return Math.abs(a);
	}

	public static long nok(int a , int b ) {
		if (a == 0 || b == 0) return 0;
		return Math.abs(a * (b / del(a, b)));
	}
}