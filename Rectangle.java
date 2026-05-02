public class Rectangle extends Point{
	int width;
	int length;
	double diagonal;
	int prmtr;
	double area;
	Point p,q;
	
	Rectangle(int a,int b,int c,int d){
		this.p = new Point(a,b);
		this.q = new Point(c,d);
	}
	void setWidth(){
		this.width = Math.abs((p.getY() - q.getY()));
	}
	void setLength(){
		this.length = Math.abs((p.getX() - q.getX()));
	}
	int getWidth(){
		return this.width;
	}
	int getLength(){
		return this.length;
	}
	void calculatePerimeter(){
		this.prmtr = 2 * (this.width +  this.length);
	}
	void calculateArea(){
		this.area = width * length;
	}
	int getPerimeter(){
		return this.prmtr;
	}
	void setDiagonal(){
		this.diagonal = Math.sqrt(Math.pow(width,2) + Math.pow(length,2));
	}
	double getDiagonal(){
		return this.diagonal;
	}
	double getArea(){
		return this.area;
	}
	Point getPoint(int a){
		return (a == 0)?this.p:this.q;
	}
	public static void main(String[] args){
		Rectangle rec = new Rectangle(Integer.parseInt(args[0]),Integer.parseInt(args[1]),
							Integer.parseInt(args[2]),Integer.parseInt(args[3]));
		Point p1 = rec.getPoint(0);
		Point p2 = rec.getPoint(1);
		rec.setWidth();
		rec.setLength();
		rec.calculatePerimeter();
		rec.setDiagonal();
		rec.calculateArea();
		System.out.println("Create a rectangle with diagonal points, p = ("+p1.getX()+","
						   +p1.getY()+") and q = ("+p2.getX()+","+p2.getY()+")");
		System.out.printf("The diagonal: %.2f\n",rec.getDiagonal());
		System.out.printf("The perimeter: %d\n",rec.getPerimeter());
		System.out.printf("The area: %.2f\n",rec.getArea());
	}
}