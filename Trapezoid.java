import java.io.PrintStream;

public class Trapezoid extends Point {
   double sideTop;
   double sideBottom;
   double sideLeft;
   double sideMiring;
   double area;
   double prmtr;
   Point p1;
   Point p2;
   Point p3;
   Point p3star;

   public Trapezoid() {
      super(0, 0);
   }

   void setPoints(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.p1 = new Point(var1, var2);
      this.p2 = new Point(var3, var4);
      this.p3 = new Point(var5, var6);
      this.p3star = new Point(var3, var6);
   }

   double calculateDistance(Point var1, Point var2) {
      int var3 = var1.getX() - var2.getX();
      int var4 = var1.getY() - var2.getY();
      return Math.sqrt(Math.pow((double)var3, 2.0) + Math.pow((double)var4, 2.0));
   }

   void setSideTop() {
      this.sideTop = this.calculateDistance(this.p1, this.p2);
   }

   void setSideBottom() {
      this.sideBottom = this.calculateDistance(this.p3, this.p3star);
   }

   void setSideLeft() {
      this.sideLeft = (double)Math.abs(this.p1.getY() - this.p3.getY());
   }

   void setSideMiring() {
      this.sideMiring = this.calculateDistance(this.p2, this.p3star);
   }

   void calculateArea() {
      this.area = 0.5 * (this.sideTop + this.sideBottom) * this.sideLeft;
   }

   void calculatePerimeter() {
      this.prmtr = this.sideTop + this.sideBottom + this.sideLeft + this.sideMiring;
   }

   double getSideTop() {
      return this.sideTop;
   }

   double getSideBottom() {
      return this.sideBottom;
   }

   double getSideLeft() {
      return this.sideLeft;
   }

   double getSideMiring() {
      return this.sideMiring;
   }

   double getArea() {
      return this.area;
   }

   double getPerimeter() {
      return this.prmtr;
   }

   Point getPoint(int var1) {
      switch (var1) {
         case 0:
            return this.p1;
         case 1:
            return this.p2;
         case 2:
            return this.p3;
         case 3:
            return this.p3star;
         default:
            return null;
      }
   }

   public static void main(String[] var0) {
      Trapezoid var1 = new Trapezoid();
      int var2 = Integer.parseInt(var0[0]);
      int var3 = Integer.parseInt(var0[1]);
      int var4 = Integer.parseInt(var0[2]);
      int var5 = Integer.parseInt(var0[3]);
      int var6 = Integer.parseInt(var0[4]);
      int var7 = Integer.parseInt(var0[5]);
      var1.setPoints(var2, var3, var4, var5, var6, var7);
      var1.setSideTop();
      var1.setSideBottom();
      var1.setSideLeft();
      var1.setSideMiring();
      var1.calculateArea();
      var1.calculatePerimeter();
      System.out.println("Creating a trapezoid with points:");
      PrintStream var10000 = System.out;
      int var10001 = var1.getPoint(0).getX();
      var10000.println("  P1  = (" + var10001 + ", " + var1.getPoint(0).getY() + ")");
      var10000 = System.out;
      var10001 = var1.getPoint(1).getX();
      var10000.println("  P2  = (" + var10001 + ", " + var1.getPoint(1).getY() + ")");
      var10000 = System.out;
      var10001 = var1.getPoint(2).getX();
      var10000.println("  P3  = (" + var10001 + ", " + var1.getPoint(2).getY() + ")");
      var10000 = System.out;
      var10001 = var1.getPoint(3).getX();
      var10000.println("  P3* = (" + var10001 + ", " + var1.getPoint(3).getY() + ") otomatis");
      System.out.printf("Side Top (atas)    : %.2f\n", var1.getSideTop());
      System.out.printf("Side Bottom (bawah): %.2f\n", var1.getSideBottom());
      System.out.printf("Side Left (tinggi) : %.2f\n", var1.getSideLeft());
      System.out.printf("Side Miring        : %.2f\n", var1.getSideMiring());
      System.out.printf("The area           : %.2f\n", var1.getArea());
      System.out.printf("The perimeter      : %.2f\n", var1.getPerimeter());
   }
}

