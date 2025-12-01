package constructor;

public class pen {
    int price;
    String brand;
    String color;
    
    pen (int price, String brand, String color){
    	this.price=price;
    	this.brand=brand;
    	this.color=color;
    }
    public void display() {
    	System.out.println(price);
    	System.out.println(color);
    }
    public static void main(String[] args) {
		pen p1=new pen(20,"doems","black");
		p1.display();
		System.out.println(p1.brand);
	}
}
