package information.homework_1;

import static information.homework_1.Solution_3.extendedEuclideanAlgorithm;

// Нахождение мультипликативного обратного
public class Solution_4 {
    public static void main(String[] args) {
        System.out.println(findModularInverse(261, 133));
        System.out.println(findModularInverse(119, 567));
        System.out.println(findModularInverse(17, 81));
    }

    public static long findModularInverse(long a, long m) {
        long[] result = extendedEuclideanAlgorithm(a, m);
        long gcd = result[0];
        long x = result[1];

        if (gcd != 1) {
            return -1;
        }

        return ((x % m) + m) % m;
    }
}
