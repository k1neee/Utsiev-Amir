import java.util.Scanner;

public class Робот {
    static int minimum(int energy) {
        if (energy < 0) throw new IllegalArgumentException("Нужна неотрицательная энергия");
        int[] count = new int[energy + 1];
        for (int units = 1; units <= energy; units++) {
            int previous = count[units - 1];
            if (units >= 4) previous = Math.min(previous, count[units - 4]);
            if (units >= 6) previous = Math.min(previous, count[units - 6]);
            count[units] = previous + 1;
        }
        return count[energy];
    }

    public static void main(String[] args) {
        System.out.println(minimum(new Scanner(System.in).nextInt()));
    }
}
