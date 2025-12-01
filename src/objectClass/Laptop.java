package objectClass;

public class Laptop {
 String brand;
 int price;
 String color;
 
 Laptop( int price,String color,String brand){
	this.price=price;
	this.color=color;
	this.brand=brand;
 }
 
 public static void main(String[] args) {
	Laptop l=new Laptop(35000,"black","hp");
	Laptop l1=new Laptop(35000,"black","hp");
	
	System.err.println(l.toString());
	System.err.println(l1.toString());
}
// @Override
// public String toString() {
//	return "brand :"+ brand   +"  price :"+price ;
// }
 
}
