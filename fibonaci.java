import java.util.Scanner;
public class fibonaci {
    public static void main(String[] args) {
        int n, last =1, last2=0, a;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Put the term of fibonaci: ");
            n= scanner.nextInt();
            for(int i=3; i<=n; i++) {
                a= last + last2;
                last2= last;    
                last = a;
            }
        System.out.println("The result: " + last);
    }
}