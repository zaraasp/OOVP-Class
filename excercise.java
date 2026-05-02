import java.util.Scanner;

public class excercise {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Calculate Fibonacci (T/F): ");
        String ans = sc.next();

        if (ans.equalsIgnoreCase("T")) {

            //FIBONACCI 
            int n, last = 1, last2 = 0, a;
            System.out.print("Put the term of fibonacci: ");
            n = sc.nextInt();

            for (int i = 3; i <= n; i++) {
                a = last + last2;
                last2 = last;
                last = a;
            }

            System.out.println("The result: " + last);

        } else {

            //FACTORIAL
            int n, result = 1;
            System.out.print("Put the number: ");
            n = sc.nextInt();

            for (int i = 2; i <= n; i++) {
                result *= i;
            }

            System.out.println("The result: " + result);
        }

        sc.close();
    }
}
