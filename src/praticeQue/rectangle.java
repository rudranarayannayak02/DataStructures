package praticeQue;

public  class rectangle extends shape {
	int l,b;
	rectangle(int l,int b){
		this.l=l;
		this.b=b;
	}
	@Override
	public double area() {
	 return l*b;	
	}
	@Override
	public double perimeter() {
		return 2*(l+b);
	}
	

}
