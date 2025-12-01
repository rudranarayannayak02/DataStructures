package DSA_in_Array;

import java.util.Scanner;

public class ArrayInputOutput {
   public static void main(String[] args) {
	int []arr= {12,-34,76,-9,45};
	System.out.println(arr[0]);
	System.out.println(arr[1]);
	System.out.println(arr[2]);
	System.out.println(arr[3]);
	System.out.println(arr[4]);
	
	
	System.out.println("==========Using Loop=====================");
	
	for(int i=0;i<=arr.length-1;i++) {
		System.out.println(arr[i]);
	}
	  System.out.println("====Array with Default Value=========");
	  
	 // Array print with default value
//     int [] a=new int[4];
//     for(int i=0;i<a.length;i++) {
//    	 System.out.println(a[i]);
//     }Scanner sc= new Scanner(System.in);
//     System.out.println("Enter The Number To Insert In Array : ");
//     for(int i=0;i<a.length;i++) {
//    	 a[i]=sc.nextInt();
//    	
//     }
//     for(int i=0;i<a.length;i++) {
//    	 System.out.println(a[i]);
//     }
     
     //Array with user input
     
//     
     
     //Print only negetive number of given array
     
     int ar[]= {12,-16,14,-8,-7};
     for(int i=0;i<ar.length;i++) {
    	 if(ar[i]<0) {
    		 System.out.println(ar[i]);
    	 }
  }
     // print the sum of element of the Array
     int b []= {10,20,30,40};
     int sum=0;
     for(int i=0;i<b.length;i++) {
    	 sum+=b[i];
     }
     System.out.println(sum);
     
   // print maximum number in array  
     int max=0;
     for(int i=0;i<b.length;i++) {
    	 if(max<b[i]) {
    		 max=b[i];
    	 }
     }
     System.out.println(max);
     
     
     //print the product of array
       int product =b[0];
       for(int i=1;i<b.length;i++) {
      	 product*=b[i];
       }
       System.out.println(product);
       
       int []m= {2,4,6,8,10};
       for(int i=0;i<m.length;i++) {
    	   if(i%2==0) {
    		   m[i]*=2;
    	   }
    	   else {
    		   m[i]+=10;
    	   }
    	   System.out.println(m[i]);
       }
       
       
}
}
