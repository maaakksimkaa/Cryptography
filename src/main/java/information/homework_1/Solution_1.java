package information.homework_1;

// Даны два целых числа: a и b, и вам нужно найти частное (q = a div b) и остаток (r = a mod b).
/*
 * Класс для вычисления частного (div) и остатка (mod)
 * Доказательство знания темы: целое деление и остатки
 * Формулы:
 * - Частное: q = a div b
 * - Остаток: r = a mod b
 * - Проверка: a = b * q + r, где 0 <= r < |b|
 */
/*
Случаи:
1. a = 0.
2. a > 0, b > 0.
3. a < 0, b > 0.
4. a < |b|.
5. a < 0, b < 0.
*/
public class Solution_1 {

    public static class DivisionResult {
        public long quotient;
        public long remainder;

        public DivisionResult(long quotient, long remainder) {
            this.quotient = quotient;
            this.remainder = remainder;
        }

        @Override
        public String toString() {
            return String.format("q = %d, r = %d", quotient, remainder);
        }
    }

    public static DivisionResult divideAndModulo(long a, long b) {
        if (b == 0) {
            throw new IllegalArgumentException("Делитель не может быть 0!");
        }

        long q = a / b;
        long r = a % b;

        if (r < 0) {
            if (b > 0) {
                q--;
                r += b;
            } else {
                q++;
                r -= b;
            }
        }

        return new DivisionResult(q, r);
    }

    public static boolean verify(long a, long b, long q, long r) {
        boolean condition1 = (a == b * q + r);
        boolean condition2 = (r >= 0 && r < Math.abs(b));
        return condition1 && condition2;
    }

    public static void main(String[] args) {
        int[][] testCases = {
                {56, 13},
                {-1, 13},
                {1409, 32},
                {-12, 21},
                {-38, 9},
                {13, 54},
                {-1880, 41},
                {-1608, 40},
                {1116, 43},
                {22, 9}
        };

        for (int i = 0; i < testCases.length; i++) {
            long a = testCases[i][0];
            long b = testCases[i][1];

            DivisionResult result = divideAndModulo(a, b);
            long q = result.quotient;
            long r = result.remainder;

            boolean isValid = verify(a, b, q, r);

            System.out.println("Тест " + (i + 1)
                    + ". Результат: a = " + a
                    + ", b = " + b
                    + ", q = " + q
                    + ", r = " + r
                    + ", Проверка = " + isValid);

        }

    }

}

