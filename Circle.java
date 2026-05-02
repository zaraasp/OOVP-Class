public class Circle extends Point{
	double radius,area,prmtr;
	Point p,q;
	void setPoints(int a,int b,int c,int d){
		this.p = new Point(a,b);
		this.q = new Point(c,d);
	}
	void setRadius(Point p,Point q){
		//System.out.println("Px: "+p.getX()+" Py: "+p.getY()+"Qx: "+q.getX()+" Qy: "+q.getY());
		int a = (p.getX()-q.getX());
		int b = (p.getY()-q.getY());
		this.radius = Math.sqrt(Math.pow(a,2) + Math.pow(b,2));
	}
	void calculateArea(){
		this.area = Math.PI * Math.pow(this.radius,2);
	}
	void calculatePerimeter(){
		this.prmtr = 2 * Math.PI * this.radius;
	}
	double getRadius(){
		return radius;
	}
	double getArea(){
		return area;
	}
	double getPerimeter(){
		return prmtr;
	}
	Point getPoint(int i){
		return (i==0)?this.p:this.q;
	}
	public static void main(String[] args){
		Circle crcl = new Circle();
		int a = Integer.parseInt(args[0]);
		int b = Integer.parseInt(args[1]);
		int c = Integer.parseInt(args[2]);
		int d = Integer.parseInt(args[3]);
		//System.out.println("a: "+a+" b: "+b+" c: "+c+" d: "+d);
		crcl.setPoints(a,b,c,d);
		crcl.setRadius(crcl.getPoint(0),crcl.getPoint(1));
		//crcl.setRadius(p,q);
		crcl.calculateArea();
		crcl.calculatePerimeter();
		Point pt = crcl.getPoint(0);
		//System.out.println("Creating a circle with (" +pt.getX()+ "," +pt.getY()+") as the center");
		//System.out.printf("The radius: %.2f\n",crcl.getRadius());
		//System.out.printf("The area: %.2f\n",crcl.getArea());
		//System.out.printf("The perimeter: %.2f\n",crcl.getPerimeter());
		System.out.println("The radius of it: " +Math.round(crcl.getRadius()*100.0)/100.0);
		System.out.println("The area of it: " +Math.round(crcl.getArea()*100.0)/100.0);
		System.out.println("The perimeter of it: " +Math.round(crcl.getPerimeter()*100.0)/100.0);
	}
}