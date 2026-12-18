import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;

public class Task4 {
    public static void main(String[] args) throws IOException {
        String text = Files.readString(Paths.get(args[0])).replace("\uFEFF", "");
        String[] parts = text.trim().split("\\s+");
        int[] numbers = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            numbers[i] = Integer.parseInt(parts[i]);
        }

        Arrays.sort(numbers);
        int median = numbers[numbers.length / 2];
        long moves = 0;
        for (int number : numbers) {
            moves += Math.abs((long) number - median);
        }

        if (moves <= 20) {
            System.out.println(moves);
        } else {
            System.out.println("20 ходов недостаточно для приведения всех элементов массива к одному числу");
        }
    }
}
