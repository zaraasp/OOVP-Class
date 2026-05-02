import java.util.Scanner;
public class day3 {
    int x;
    int y;
    
    public void SetX(int a) {
        x = a;
    }
    public void SetY(int b) {
        y = b;
    }
    public int GetX() {
        return x;
    }
    public int GetY() {
        return y;
    }
    
    //public Point(int a,int b){ // constracture= specific method that is called when an object is created
      //  this.x = a;
        //this.y = b;
    //}

    //public Point(){}
    
    public static void main(String[] args) {
        Point p = new Point(1,2);
        System.out.println("x and y values of p are: " + p.GetX() + " and " + p.GetY());
        Point p1 = new Point();
        Scanner sc = new Scanner(System.in);
        System.out.print("put value of x: ");
        int a = sc.nextInt();
        System.out.print("put value of y: ");
        int b = sc.nextInt();
        /*p1.SetX(a);
        p1.SetY(b);
        System.out.println("x and y values of p are: " + p.GetX() + " and " + p.GetY());*/
    }
}

