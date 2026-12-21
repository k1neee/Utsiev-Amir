import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Выберите задачу: 1 — чётность, 2 — знак, 3 — билет, 4 — максимум, 5 — сумма");
        switch (in.nextInt()) {
            case 1 -> System.out.println(in.nextInt() % 2 == 0 ? "Чётное" : "Нечётное");
            case 2 -> {
                int x = in.nextInt();
                System.out.println(x == 0 ? "Ноль" : x < 0 ? "Отрицательное" : "Положительное");
            }
            case 3 -> {
                System.out.println("Введите возраст и наличие паспорта (true/false)");
                int age = in.nextInt();
                boolean hasPassport = in.nextBoolean();
                System.out.println(age >= 18 && hasPassport ? "Одобрено" : "Отказано");
            }
            case 4 -> {
                int largest = in.nextInt();
                for (int i = 0; i < 2; i++) largest = Math.max(largest, in.nextInt());
                System.out.println(largest);
            }
            case 5 -> {
                long n = in.nextInt();
                System.out.println(n > 0 ? n * (n + 1) / 2 : 0);
            }
            default -> System.out.println("Номер задачи от 1 до 5");
        }
    }
}
