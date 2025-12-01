package collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class methodOfCollection {
  public static void main(String[] args) {
	 ArrayList<String> c1= new ArrayList<>();
	  
	  // to add obj
	  c1.add("string");
	  c1.add("Stri");
	  c1.add("b");
	  c1.add("fgfg");
	  c1.add("tyyty");
	  System.out.println(c1);
	  
	  //remove obj
	  c1.remove("string");
	  c1.remove(2);
	  System.out.println(c1);
	  System.out.println(c1.get(2));
	  for(Object r:c1) {
		  System.out.println(r);
	  }
	  Iterator it=c1.iterator();
	  while(it.hasNext()) {
		  System.out.println(it.next());
	  }
}
}
