import java.util.Scanner;

record Parcel(String address, int weight) {
    Parcel {
        address = address.strip();
        if (address.isEmpty()) throw new IllegalArgumentException("Укажите адрес доставки.");
        if (weight < 1 || weight > 20) {
            throw new IllegalArgumentException("Допустимый вес от 1 до 20 кг.");
        }
    }
}

public class Посылка {
    static Parcel read(Scanner console) {
        while (true) {
            System.out.println("Адрес доставки:");
            String destination = console.nextLine();
            System.out.println("Вес в килограммах:");
            String input = console.nextLine();
            try {
                return new Parcel(destination, Integer.parseInt(input.strip()));
            } catch (NumberFormatException error) {
                System.out.println("Вес укажите целым числом.");
            } catch (IllegalArgumentException error) {
                System.out.println(error.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        System.out.println(read(new Scanner(System.in)));
    }
}
