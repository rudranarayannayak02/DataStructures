package set;

public class chair {
     int price;
     String color;
     chair(int price , String color){
    	 this.price=price;
    	 this.color =color;
     }
     @Override
     public String toString() {
    	 return "price:"+ price + "color :" + color ;
    }
}