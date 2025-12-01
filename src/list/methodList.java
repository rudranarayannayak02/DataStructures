package list;

import java.util.ArrayList;
import java.util.List;

public class methodList {
	public static void main(String[] args) {
		List c= new ArrayList();
		c.add("jyoti");
		c.add("ankit");
		c.add("rudra");
		c.add("rajni");
		c.add("rishab");
		System.out.println(c);
		
		//to add
		c.add(2,"manas");
		System.out.println(c);
		
		List d=new ArrayList();
		System.out.println(d);
		
		d.addAll(0,c);
		d.set(2, "xyz");
		System.out.println(d);
		
		//to remove
		d.remove(2);
		System.out.println(d);
	}

}
