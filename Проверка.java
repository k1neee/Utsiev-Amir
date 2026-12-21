public class Проверка {
    public static void условие(boolean выполнено, String описание) {
        if (!выполнено) throw new AssertionError(описание);
    }

    public static void main(String[] args) {
        System.out.println("Первая программа запущена");
    }
}
