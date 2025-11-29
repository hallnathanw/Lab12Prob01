public class Lab12Prob01 {

    public static long recursiveAbstract(int n) {
        if (n == 0) return 1L;
        if (n == 1) return 3L;
        if (n == 2) return 4L;
        // f(n) = f(n-3) * ( f(n-2) - f(n-1) )
        long a = recursiveAbstract(n - 3);
        long b = recursiveAbstract(n - 2);
        long c = recursiveAbstract(n - 1);
        return a * (b - c);
    }

    public static void main(String[] args) {
        System.out.println("First 8 values of the sequence:");
        for (int i = 0; i < 8; i++) {
            System.out.printf("f(%d) = %d%n", i, recursiveAbstract(i));
        }
        // output: 1, 3, 4, -1, 15, -64, -79, 225
    }
}
