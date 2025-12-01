package ArrayList;

import java.util.ArrayList;

public class Task2 {
public static void main(String[] args) {
	ArrayList a= new ArrayList();
	
 	Student s1= new Student(10,"rudra");
 	Student s2= new Student(11,"rudr");
 	Student s3= new Student(12,"rud");
 	
 	a.add(s1);
 	a.add(s2);
 	a.add(s3);
 	System.out.println(a);


for(int i=0;i<a.size();i++) {
	System.out.println(a.get(i));
}
   }
}
