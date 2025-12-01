package comparableComparator;

import java.util.ArrayList;
import java.util.Collections;

public class SortExample {
  public static void main(String[] args) {
	ArrayList<Emp> ar= new ArrayList<>();
	ar.add(new Emp(105,"Rudra",20000.00));
	ar.add(new Emp(102,"Abhi",10000.00));
	ar.add(new Emp(101,"Chintu",30000.00));
	
	//Before Sorting
	System.out.println(ar);
	
	// comparable
	Collections.sort(ar);
	System.out.println(ar);
	//comparator
	 Collections.sort(ar, new IdComparator());
	 for(Emp e:ar) {
		 System.out.println("name : "+" "+e.getName()+" "+"id : "+ e.getId());
	 }
	 //nameComparator
	 Collections.sort(ar,new NameComparator());
	 System.out.println(ar);
	
}
}
