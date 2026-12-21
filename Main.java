public class Main {
    public static void main(String[] args) {
        String task = args.length == 0 ? "2" : args[0];
        switch (task) {
            case "1" -> Расписание.main(args);
            case "2" -> Посылка.main(args);
            case "3" -> Касса.main(args);
            default -> System.out.println("1 — расписание, 2 — посылка, 3 — касса");
        }
    }
}
