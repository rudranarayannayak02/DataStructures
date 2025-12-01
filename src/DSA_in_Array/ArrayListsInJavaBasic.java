package DSA_in_Array;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListsInJavaBasic {
  public static void main(String[] args) {
	ArrayList<Integer> arr=new ArrayList<>();
	arr.add(12);
	arr.add(5);
	arr.add(45);
	System.out.println(arr);
	int b= arr.get(2);
	System.out.println(b);
	arr.set(1,55);
	System.out.println(arr);
	System.out.println(arr.size());
	for(int e:arr) {
		System.out.println(e);
	}
	//[12,55,45]
	arr.add(20); //[12,55,45,20]
	arr.add(1,11); //[12,11,55,45,20]
	arr.remove(1);
	Collections.reverse(arr);
	System.out.println(arr);
	
}
}
