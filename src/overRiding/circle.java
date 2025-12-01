package overRiding;

public class circle extends shape {
	double rad;
	circle(double rad)
	{
		this.rad=rad;
	}
	@Override
	public void area() {
		double area=3.14*rad*rad;
		System.out.println("area of circle :"+ area);
	}
    public void perimeter() {
    	 double perimeter=3.14*2*rad;
    	 System.out.println("perimter of circlr :"+perimeter);
    }
}
