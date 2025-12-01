package interfacee;

public class digitalCalculator implements Calculator {
	int a,b;
	digitalCalculator(int a,int b){
		this.a=a;
		this.b=b;
	}
	
	@Override
	public void add() {
		System.out.println(a+b);
	}
	
	@Override
	public void sub() {
		System.out.println(a-b);
	}
	
	@Override
	public void multiplication() {
		System.out.println(a*b);
	}
	@Override
	public void div() {
		System.out.println(a/b);
	}

}
