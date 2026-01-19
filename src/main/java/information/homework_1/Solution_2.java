package information.homework_1;

public class Solution_2 {

    public static void main(String[] args) throws Exception {
        long[][] testCases = {
                {7898, 25215},
                {12, -63},
                {3991, 8541},
                {30153, 30152},
                {511, 301},
                {19860, 0},
                {24214, 24214}
        };
        for (int i = 0; i < testCases.length; i++) {
            long a = testCases[i][0];
            long b = testCases[i][1];
            long result = Euclids(a, b);

            System.out.println("Тест " + (i + 1)
                    + ". a = " + a
                    + ", b = " + b
                    + ", Результат = " + result);

        }
    }

    public static long Euclids(long a, long b) throws Exception {

        if(a == 0 && b == 0) throw new Exception("Неопределено");
        if(a == 0) return Math.abs(b);
        if(b == 0) return Math.abs(a);

        a = Math.abs(a);
        b = Math.abs(b);

        while(b != 0) {
            long tmp = b;
            b = a % b;
            a = tmp;
        }

        return a;
    }
}
