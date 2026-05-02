import java.util.Scanner;

public class CheckFiboOrFactorial {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Put the number: ");
        int n = scanner.nextInt();

        boolean isFibonacci = checkFibonacci(n);

        if (isFibonacci) {
            System.out.println("TRUE");
        } else {
            System.out.println("FALSE");
        }
    }

    //Fibonacci checker
    static boolean checkFibonacci(int n) {
        int a = 0, b = 1, c;

        if (n == 0 || n == 1) {
            return true;
        }

        while (b <= n) {
            c = a + b;
            a = b;
            b = c;

            if (b == n) {
                return true;
            }
        }
        return false;
    }
}
