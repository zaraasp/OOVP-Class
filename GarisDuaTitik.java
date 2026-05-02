import java.util.Scanner;

public class GarisDuaTitik {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input titik pertama
        System.out.print("Put the x1: ");
        double x1 = input.nextDouble();
        System.out.print("put the y1: ");
        double y1 = input.nextDouble();

        // Input titik kedua
        System.out.print("Masukkan x2: ");
        double x2 = input.nextDouble();
        System.out.print("Masukkan y2: ");
        double y2 = input.nextDouble();

        // Cek apakah garis vertikal
        if (x1 == x2) {
            System.out.println("Garis adalah garis vertikal dengan persamaan:");
            System.out.println("x = " + x1);
        } else {
            // Hitung gradien dan konstanta
            double m = (y2 - y1) / (x2 - x1);
            double c = y1 - (m * x1);

            // Tampilkan hasil
            System.out.println("Persamaan garisnya adalah:");
            System.out.println("y = " + m + "x + " + c);
        }

        input.close();
    }
}
