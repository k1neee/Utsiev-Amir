import java.util.Scanner;

public class task26 {
	public static void main (String[] args){
		Scanner scanner = new Scanner (System.in);
		System.out.println("Введите число ");
		int a = scanner.nextInt();
		if (a < 0 || a > 92) {
		    System.out.println("Введите число от 0 до 92");
		    return;
		}
		System.out.println(fibonacci(a));
	}

	public static long fibonacci(int a) {
		if (a < 0 || a > 92) throw new IllegalArgumentException();
		return fibonacci(a, new long[a + 1]);
	}

	private static long fibonacci(int a, long[] saved) {
		if (a == 0){
			return 0;
		}
		if (a == 1){
			return 1;
		}
		if (saved[a] == 0) {
			saved[a] = fibonacci(a - 1, saved) + fibonacci(a - 2, saved);
		}
		return saved[a];
	}
}