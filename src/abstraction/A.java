package abstraction;

public interface A {
	private void m1() {
		System.out.println("non-static method");
}
public static void m2() {
	System.out.println("static method");
}	
public static void main(String[]args) {
	m2();
	A b=new A();
	a.A;
}

}
