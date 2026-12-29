import java.io.File;
import java.util.Scanner;

public class Main {
    static boolean inside(int x, int low, int high) {
        return x > low && x < high;
    }

    public static void main(String[] args) throws Exception {
        String path = args.length == 0 ? "1111.txt" : args[0];
        int min37 = Integer.MAX_VALUE;
        int max73 = Integer.MIN_VALUE;

        // Первый проход: находим границы интервала.
        try (Scanner file = new Scanner(new File(path))) {
            while (file.hasNextInt()) {
                int x = file.nextInt();
                if (x % 37 == 0 && x < min37) min37 = x;
                if (x % 73 == 0 && x > max73) max73 = x;
            }
        }
        if (min37 == Integer.MAX_VALUE || max73 == Integer.MIN_VALUE) {
            System.out.println("Границы не найдены.");
            return;
        }

        int low = Math.min(min37, max73);
        int high = Math.max(min37, max73);
        int count = 0;
        int minSum = Integer.MAX_VALUE;

        // Второй проход: проверяем соседние элементы.
        try (Scanner file = new Scanner(new File(path))) {
            if (file.hasNextInt()) {
                int previous = file.nextInt();
                while (file.hasNextInt()) {
                    int current = file.nextInt();
                    if (inside(previous, low, high) != inside(current, low, high)) {
                        count++;
                        minSum = Math.min(minSum, previous + current);
                    }
                    previous = current;
                }
            }
        }
        System.out.println("Границы: " + min37 + ", " + max73);
        System.out.println("Количество пар: " + count);
        System.out.println("Минимальная сумма: " + (count == 0 ? -1 : minSum));
    }
}
