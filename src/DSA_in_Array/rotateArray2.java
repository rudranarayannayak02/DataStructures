package DSA_in_Array;

import java.util.Arrays;

public class rotateArray2 {
  public static void main(String[] args) {
	int []arr= {2,3,4,5,6,7};
	int n=arr.length;
	int d=3;
	reverse(arr,0,d-1);
	reverse(arr,d,n-1);
	reverse(arr,0,n-1);
    System.out.println(Arrays.toString(arr));
}
  public static void reverse(int[]arr,int i, int j) {
	  while(i<j) {
		  int temp= arr[i];
		  arr[i]=arr[j];
		  arr[j]=temp;
		  i++;
		  j--;
	  }
	  
  }
  
}
