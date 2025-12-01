package objectClass;

public class A {
  public static void main(String[] args) {
	A a1= new A();
	A a2= new A();
	A a3= a1;
	System.out.println(a1==a3);
}
}
