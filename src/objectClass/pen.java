package objectClass;

public class pen {
	String color;
	int price;
	pen(String color,int price){
		this.color=color;
		this.price=price;
	}
	
	public boolean equals(Object o) {
		pen e=(pen)o;
		return this.color==e.color && this.price==e.price;
	}
	public int hashCOde() {
		return color.hashCode() + Integer.hashCode(price);
	}
	public static void main(String[] args) {
		pen p=new pen("black",10);
		pen p1=new pen ("black",10);
		pen p3=p;
		System.out.println(p.equals(p1));
		System.out.println(p1==p);
		System.out.println(p1.hashCOde());
		System.out.println(p3.hashCOde());
	}

}
