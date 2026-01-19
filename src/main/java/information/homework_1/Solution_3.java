package information.homework_1;

// Расширенный алгоритм Евклида.
public class Solution_3 {

    public static long[] extendedEuclideanAlgorithm(long a, long b) {
        if (b == 0) {
            if (a >= 0) {
                return new long[]{a, 1, 0};
            } else {
                return new long[]{-a, -1, 0};
            }
        }

        long q = a / b;
        long r = a % b;
        long[] result = extendedEuclideanAlgorithm(b, r);

        long gcd = result[0];
        long x1 = result[1];
        long y1 = result[2];

        long x = y1;
        long y = x1 - q * y1;

        return new long[]{gcd, x, y};
    }

    public static void verify(long a, long b, long[] result) {
        long gcd = result[0];
        long x = result[1];
        long y = result[2];

        long check = a * x + b * y;

        System.out.printf("gcd(%d, %d) = %d%n", a, b, gcd);
        System.out.printf("x = %d, y = %d%n", x, y);
        System.out.printf("Проверка: %d * %d + %d * %d = %d%n", a, x, b, y, check);
        System.out.printf("Верно: %s%n\n", check == gcd ? "ДА" : "НЕТ");
    }

    public static void main(String[] args) {
        long[][] testCases = {
                {261, 233},
                {119, 567},
                {127, 246}
        };

        for (long[] pair : testCases) {
            long[] result = extendedEuclideanAlgorithm(pair[0], pair[1]);
            verify(pair[0], pair[1], result);
        }
    }
}
