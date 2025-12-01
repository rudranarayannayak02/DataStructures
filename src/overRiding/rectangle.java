package overRiding;

public class rectangle extends shape {
	int a;
	int b;
	rectangle(int a,int b)
	{
		this.a=a;
		this.b=b;
	}
	@Override
	public void area()
	{
		int area=a*b;
		System.out.println("area of rectangle :" + area);
	}
	@Override
	public void perimeter()
	{
		int perimeter=2*(a+b);
		System.out.println("perimeter of rectangle :"+ perimeter);
	}

}
