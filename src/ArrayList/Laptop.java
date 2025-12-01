package ArrayList;

public class Laptop {
  int price;
  String brand;
  String color;
  
  Laptop(int price,String brand,String color){
	  this.price=price;
	  this.brand=brand;
	  this.color=color;
  }
  @Override
  public String toString() {
	  return "brand :"+brand + "price :"+price + "color :"+ color;
  }
}
