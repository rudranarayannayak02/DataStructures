package DSA_in_Array;

import java.util.Arrays;

public class reverseArray {
   public static void main(String[] args) {
	int []arr= {12,22,33,44,55,66};
	int n=arr.length;
	int i=0;
	int j=n-1;
	while(i<j) {
		int temp=arr[i];
		arr[i]=arr[j];
		arr[j]=temp;
		i++;
		j--;
	}
	System.out.println(Arrays.toString(arr));
}
}
