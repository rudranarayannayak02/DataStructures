package overRiding;

public class shapeDriver {
	public static void main(String[] args) {
		rectangle r=new rectangle(6,9);
		shape s=r;
		s.area();
		s.perimeter();
	}

}
