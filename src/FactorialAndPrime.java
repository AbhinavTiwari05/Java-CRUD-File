public class FactorialAndPrime {
    public static void main(String[] args) {
        int num = 5;

        int factorial = 1;
        for (int i = 1; i <= num; i++) {
            factorial *= i;
        }
        System.out.println("Factorial of " + num + " is: " + factorial);

        boolean isPrime = true;
        if (factorial<= 1) {
            isPrime = false;
        } else {
            for (int i = 2; i < factorial; i++) {
                if (factorial % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println(factorial + " is a prime number.");
        } else {
            System.out.println(factorial + " is not a prime number.");
        }
    }
}
