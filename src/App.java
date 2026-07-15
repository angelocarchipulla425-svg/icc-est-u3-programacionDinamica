
public class App {
    public static void main(String[] args) throws Exception {
        //runFibonaci();
        //runFibonaciRecPD();
        //runFibonaciIter();
        //runFibonaciIter2();

        Maze maze = new Maze();
    }

    
    private static void runFibonaciIter2() {
        long startTime = System.nanoTime();
        int num = 48;
        long i = fibonaciIter2(num);
        long endTime = System.nanoTime();
        long executionTime = endTime - startTime;

        double milliseconds = (executionTime / 1_000_000.0);

        System.out.println("Finbonaci de " + num + " es " + i + "  en: " + milliseconds + " milliseconds");
    }

    public static long fibonaciIter2(int num) { // complejidad O(n) en la espacial y temporal 
        if (num <= 1) return num;
        int a = 0;
        int b = 1;
        int res = 0;
        for (int i = 2; i <= num; i++) {
            res = a + b;
            a = b;
            b = res;
        }
        return res;
    }
    
    private static void runFibonaciIter() {
        long startTime = System.nanoTime();
        int num = 48;
        long i = fibonaciIter(num);
        long endTime = System.nanoTime();
        long executionTime = endTime - startTime;

        double milliseconds = (executionTime / 1_000_000.0);

        System.out.println("Finbonaci de " + num + " es " + i + "  en: " + milliseconds + " milliseconds");
    }

    public static long fibonaciIter(int num) { // complejidad O(n) en la espacial y temporal 
        if (num <= 1) return num;
        long [] dp = new long[num + 1];
        dp[0] = 0; dp [1] = 1;
        for (int i = 2; i <= num; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[num];
    }

    private static void runFibonaciRecPD() {
        long startTime = System.nanoTime();
        int num = 48;
        long[] cache = new long[num + 1];
        long i = getFibonacciRecPD(num, cache);
        long endTime = System.nanoTime();
        long executionTime = endTime - startTime;

        double milliseconds = (executionTime / 1_000_000.0);

        System.out.println("Finbonaci de " + num + " es " + i + "  en: " + milliseconds + " milliseconds");
    }

    private static long getFibonacciRecPD(int n, long [] memo) {
        if (n <= 1)
            return n;
        // Si la posición del arreglo es diferente de 0 entra, de lo contrario va fuera del if
        if (memo[n] != 0) {
            return memo[n];
        }
        // Agarramos la posición del arreglo memo [n] para guardar la suma de su resultado 
        memo [n] = getFibonacciRecPD(n - 1, memo) + getFibonacciRecPD(n - 2, memo);
        return memo[n];
    }

    private static void runFibonaci() {
        long startTime = System.nanoTime();
        int num = 48;
        long i = getFibonacci(num);
        long endTime = System.nanoTime();
        long executionTime = endTime - startTime;

        double milliseconds = (executionTime / 1_000_000.0);

        System.out.println("Finbonaci de " + num + " es " + i + "  en: " + milliseconds + " milliseconds");

    }

    private static long getFibonacci(int i) {
        if (i <= 1) {
            return i;
        }
        return getFibonacci(i - 1) + getFibonacci(i - 2);
    }

}