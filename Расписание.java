import java.util.Scanner;

public class Расписание {
    public static void main(String[] args) {
        String[] destinations = {"Казань", "Москва", "Самара"};
        Scanner console = new Scanner(System.in);
        do {
            System.out.println("Выберите направление (1–3)");
            if (!console.hasNextLine()) return;
            try {
                int index = Integer.parseInt(console.nextLine().strip()) - 1;
                System.out.println(destinations[index]);
                return;
            } catch (NumberFormatException error) {
                System.out.println("Номер должен быть целым числом.");
            } catch (ArrayIndexOutOfBoundsException error) {
                System.out.println("Такого направления нет. Допустимы номера 1, 2 и 3.");
            }
        } while (true);
    }
}
