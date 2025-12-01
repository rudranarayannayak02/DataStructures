package ArrayList;

import java.util.ArrayList;
import java.util.List;

public class task1 {
public static void main(String[] args) {
     List a= new ArrayList();
	
 	Laptop l1= new Laptop(10000,"hp","black");
 	Laptop l2= new Laptop(20000,"dell","black");
 	Laptop l3= new Laptop(30000,"asus","black");
 	
 	a.add(l1);
 	a.add(l2);
 	a.add(l3);
 	
 	for(Object o :a) {
		System.out.println("Brand :"+((Laptop)o).brand + "  "+"Price :"+ ((Laptop)o).price);		
		
	}
 	
 	
}
}
