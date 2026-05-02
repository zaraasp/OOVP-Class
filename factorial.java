import java.util.Scanner;
public class factorial {
    public static void main(String[] args) {
        int n, result =1;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Put the number");
            n= scanner.nextInt();
            for(int i=2; i<=n; i++) result *= i;
            System.out.println("The result: " + result);
        }
    }