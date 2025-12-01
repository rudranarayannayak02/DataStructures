package set;

import java.util.HashSet;
import java.util.Set;

import ArrayList.Laptop;

public class test {
public static void main(String[] args) {
	Set<chair> s = new HashSet<>();
	
	chair c1= new chair(200,"black");
	chair c2= new chair(2500,"black");
	chair c3= new chair(300,"black");
	
	s.add(c3);
	s.add(c2);
	s.add(c1);
	  int max =0;
	  chair c=null;
	for(chair o :s) {
		if(o.price>max)
		{
			max=o.price;
			c=o;
		}
	}
	System.out.println("Details of the chair: "+c);
	
}
}

