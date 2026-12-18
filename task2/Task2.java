import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Task2 {
    static BigDecimal[] readNumbers(String file) throws IOException {
        String text = Files.readString(Paths.get(file)).replace("\uFEFF", "");
        String[] parts = text.trim().split("\\s+");
        BigDecimal[] numbers = new BigDecimal[parts.length];
        for (int i = 0; i < parts.length; i++) {
            numbers[i] = new BigDecimal(parts[i]);
        }
        return numbers;
    }

    public static void main(String[] args) throws IOException {
        BigDecimal[] ellipse = readNumbers(args[0]);
        BigDecimal[] points = readNumbers(args[1]);
        BigDecimal a2 = ellipse[2].pow(2);
        BigDecimal b2 = ellipse[3].pow(2);
        BigDecimal limit = a2.multiply(b2);

        for (int i = 0; i < points.length; i += 2) {
            BigDecimal dx = points[i].subtract(ellipse[0]);
            BigDecimal dy = points[i + 1].subtract(ellipse[1]);
            // Multiply both sides by a^2 * b^2 to avoid rounding on division.
            BigDecimal sum = dx.pow(2).multiply(b2).add(dy.pow(2).multiply(a2));
            int comparison = sum.compareTo(limit);
            if (comparison == 0) {
                System.out.println(0);
            } else if (comparison < 0) {
                System.out.println(1);
            } else {
                System.out.println(2);
            }
        }
    }
}
