public class Problem3 {

    static int add(int a, int b) {
        return a + b;
    }

    static boolean isEven(int number) {
        return number % 2 == 0;
    }

    static long findFactorial(int number) {
        long fact = 1;
        for(int i = 1; i <= number; i++) {
            fact *= i;
        }
        return fact;
    }

    public static void main(String[] args) {
        System.out.println("Sum: " + add(5, 103));
        System.out.println("Is Even: " + isEven(109036));
        System.out.println("Factorial: " + findFactorial(19));
    }
}
