import java.util.Scanner;

public class Курьер {
    static int longest(int[] costs, long budget) {
        int start = 0, best = 0;
        long remaining = budget;
        for (int end = 0; end < costs.length; end++) {
            remaining -= costs[end];
            while (remaining < 0) remaining += costs[start++];
            best = Math.max(best, end - start + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Запас энергии, число домов и расходы по порядку:");
        long budget = in.nextLong();
        int n = in.nextInt();
        if (budget < 0 || n < 0) throw new IllegalArgumentException("Отрицательные данные");
        int[] costs = new int[n];
        for (int i = 0; i < n; i++) {
            costs[i] = in.nextInt();
            if (costs[i] < 0) throw new IllegalArgumentException("Расход не может быть отрицательным");
        }
        System.out.println(longest(costs, budget));
    }
}
