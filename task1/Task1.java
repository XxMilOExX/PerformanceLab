public class Task1 {
    static String path(int n, int m) {
        StringBuilder result = new StringBuilder();
        int position = 0;
        do {
            result.append(position + 1);
            // The first element already counts towards the interval.
            position = (int) ((position + (long) m - 1) % n);
        } while (position != 0);
        return result.toString();
    }

    public static void main(String[] args) {
        int n1 = Integer.parseInt(args[0]);
        int m1 = Integer.parseInt(args[1]);
        int n2 = Integer.parseInt(args[2]);
        int m2 = Integer.parseInt(args[3]);
        System.out.println(path(n1, m1) + path(n2, m2));
    }
}
