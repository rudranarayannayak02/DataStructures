package overRiding;

public class square extends shape {
	int side;
	square(int side)
	{
		this.side=side;
	}
	@Override
	public void area()
	{
	    int area=side*side;
		System.out.println("area of square : " + area);
	}
	@Override
	public void perimeter()
	{
		int perimeter=4*side;
		System.out.println("perimeter of square :"+ perimeter);
	}
	

}
