//write a java programme to store mark of three student , itreate over the collection
package collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class dummy {
	
public static void main(String[] args) {
	
	 Collection mark= new ArrayList();
	 mark.add(70);
	 mark.add(30);
	 mark.add(80);
	 System.out.println(mark);
	 
	 Iterator i=mark.iterator();
	 
	 while(i.hasNext()) {
		 System.out.println(i.next());
	 }
	 
}
}
