package list;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class App {
 public static void main(String[] args) {
	List l=new ArrayList();
	l.add("apple");
	l.add("Banana");
	l.add("orange");
	l.add("Papaya");
	
	ListIterator li=l.listIterator();
	
	// to acess forward direction
	while(li.hasNext()) {
		System.out.println(li.next());
	}
	System.out.println("");
	
	//To access in Reverse direction
	
	ListIterator li1= l.listIterator(l.size());
	
	while(li1.hasPrevious()) {
		System.out.println(li1.previous());
	}
	
	System.out.println("");
	
	//To access the element using get method
	for (int i=l.size()-1;i>=0;i--) {
		System.out.println(l.get(i));
	}
	
	// to reverse
	for (int i=0;i<l.size();i++) {
		System.out.println(l.get(i));
	}
	
}
}
