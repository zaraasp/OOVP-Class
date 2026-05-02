public class Triangle extends Point{
	double base;
	double height;
	double prmtr;
	double area;
	Point p,q,r;
	
	Triangle(int a,int b,int c,int d,int e,int f){
		this.p = new Point(a,b);
		this.q = new Point(c,d);
		this.r = new Point(e,f);
	}
	void setBase(){
		this.base = Math.sqrt(Math.pow(p.getX()-q.getX(),2)+Math.pow(p.getY()-q.getY(),2));
	}
	void setHeight(int opt){
		Point a = new Point(q.getX()-p.getX(),q.getY()-p.getY());
		Point x = new Point(r.getX()-p.getX(),r.getY()-p.getY());
		double m = a.getX()*x.getX()+a.getY()*x.getY();
		double v = Math.pow(a.getX(),2)+Math.pow(a.getY(),2);
		double distance_x = Math.sqrt(Math.pow(x.getX(),2)+Math.pow(x.getY(),2));
		double distance_a = Math.sqrt(Math.pow((m/v)*a.getX(),2)+Math.pow((m/v)*a.getY(),2));
		this.height = Math.sqrt(Math.pow(distance_x,2)-Math.pow(distance_a,2));
	}
	void setHeight(){
		int a = -(this.q.getY()-this.p.getY());
		int b = this.q.getX()-this.p.getX();
		int c = (-a*this.p.getX()-b*this.p.getY());
		double d = Math.sqrt(Math.pow(a,2)+Math.pow(b,2));
		this.height = (Math.abs(a*this.r.getX()+b*this.r.getY()+c)/d);
	}
	void calculatePerimeter(){
		double a = Math.sqrt(Math.pow(p.getX()-r.getX(),2)+Math.pow(p.getY()-r.getY(),2));
		double b = Math.sqrt(Math.pow(q.getX()-r.getX(),2)+Math.pow(q.getY()-r.getY(),2));
		this.prmtr = a + b + this.base;
	}
	void calculateArea(){
		this.area = (this.base * this.height)/2;
	}
	double getBase(){
		return this.base;
	}
	double getHeight(){
		return this.height;
	}
	double getPerimeter(){
		return this.prmtr;
	}
	double getArea(){
		return this.area;
	}
	Point getPoint(int i){
		if(i==0)
			return this.p;
		else
			return (i==2)?this.q:this.r;
	}
	public static void main(String[] args){
		Triangle tr = new Triangle(Integer.parseInt(args[0]),Integer.parseInt(args[1]),Integer.parseInt(args[2]),
						  Integer.parseInt(args[3]),Integer.parseInt(args[4]),Integer.parseInt(args[5]));
		Point p1 = tr.getPoint(0);
		Point p2 = tr.getPoint(1);
		Point p3 = tr.getPoint(2);
		tr.setBase();
		//tr.setHeight(0);
		tr.setHeight();
		tr.calculatePerimeter();
		tr.calculateArea();
		System.out.println("Creating a triangle...");
		System.out.println("p1:("+p1.getX()+","+p1.getY()+"), p2:("+p2.getX()+","+p2.getY()+
						   "), p3:("+p3.getX()+","+p3.getY()+")");
		System.out.printf("Base: %.2f and Height: %.2f\n",tr.getBase(),tr.getHeight());
		System.out.printf("Perimeter: %.2f and Area: %.2f \n",tr.getPerimeter(),tr.getArea());
	}
}