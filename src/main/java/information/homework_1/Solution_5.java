package information.homework_1;

// Функция Эйлера
public class Solution_5 {
    public static void main(String[] args) {
        System.out.println(eulerPhi(107));
        System.out.println(eulerPhi(36));
        System.out.println(eulerPhi(8192));
        System.out.println(eulerPhi(147));
        System.out.println(eulerPhi(323));
        System.out.println(eulerPhi(54));
        System.out.println(eulerPhi(1));
    }

    public static long eulerPhi(long n) {
        long result = n;

        // Для каждого простого делителя p
        for (long p = 2; p * p <= n; p++) {
            if (n % p == 0) {
                // Убираем все множители p из n
                while (n % p == 0) {
                    n /= p;
                }
                // Применяем формулу: result *= (p - 1) / p
                result -= result / p;
            }
        }

        // Если n > 1, то это простой делитель
        if (n > 1) {
            result -= result / n;
        }

        return result;
    }
}
