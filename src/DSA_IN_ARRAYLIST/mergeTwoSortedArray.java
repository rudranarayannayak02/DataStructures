package DSA_IN_ARRAYLIST;

import java.util.Arrays;

public class mergeTwoSortedArray {
	public static void main(String[] args) {
		int []a= {1,4,5,6};
		   int[]b= {2,4,8};
		   int m=a.length;
		   int n=b.length;
		   int []c=new int[m+n];
		   int i = 0, j = 0, k = 0;
		   
		   while(i<m && j<n) {
			   if(a[i]<b[j]){
				   c[k++]=a[i++];
			   }
			   else {
				   c[k++]=b[j++];
			   }
		   }
		     while(i<m) {
		    	 c[k++]=a[i++];
		     }
		     while(j<n) {
		    	 c[k++]=b[j++];
		     }
            System.out.println(Arrays.toString(c));
	}
	
}