public class Point1 {
    int x;
    int y;

    Point1(int a, int b){
        this.x = a;
        this.y = b;
    }
    void Setx(int a){
        this.x = a;
    }
    void Sety(int b){
            this.y = b;
    }
    int Getx(){
        return x;
    }
    
    int Gety(){
        return y;
    }
}

class Circle extends Point1 {
    double radius;
    double Area;
    double Perimeter;
    
    private static double SQR(double num){
        return num * num;
    }
    
    Circle(int a, int b, int c, int d){
        super(a, b);
    }
    void ObtainRadius(Point1 P, Point1 Q){
        int a = (P.Getx()-Q.Getx());
        int b = (P.Gety()-Q.Gety());
        this.radius = Math.sqrt((SQR(a))+(SQR(b)));
    }
    void ObtainArea(){
        this.Area = Math.PI *SQR(this.radius);
    }
    void ObtainPerimeter(){
        this.Perimeter = 2*Math.PI*this.radius;
    }

        double getRadius(){
            return this.radius;
        }
        double getArea(){
            return this.Area;
        }
        double getPerimeter(){
            return this.Perimeter;
        }

    public static void main(String[] args){
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        int c = Integer.parseInt(args[2]);
        int d = Integer.parseInt(args[3]);
        
        Point1 P = new Point1(a, b);
        Point1 Q = new Point1(c, d);
        Circle C = new Circle(a,b,c,d);
        C.ObtainRadius(P,Q);
        C.ObtainArea();
        C.ObtainPerimeter();

        System.out.println("Radius is: " + C.getRadius());
        System.out.println("Area is: " + C.getArea());
        System.out.println("Perimeter is: " + C.getPerimeter());
    }
}