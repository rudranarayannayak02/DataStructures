package set;

import java.util.HashSet;
import java.util.Set;

public class removeDuplicate {
 public static void main(String[] args) {
	int []ar= {2,55,2,3,55,1,1};
	Set <Integer>s=new HashSet<>();
	for(Integer i:ar) {
		s.add(i);
	}
	  System.out.println(s.toString());
	  Object []o=s.toArray();
	  for(Object obj:s) {
		  Integer arr=(Integer)obj;
	  }
	  System.out.println(s.);
}
}
