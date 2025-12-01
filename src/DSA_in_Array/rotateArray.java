package DSA_in_Array;

import java.util.Arrays;

public class rotateArray {
   public static void main(String[] args) {
	int[]arr= {2,3,4,5,6,7};
	int d=2;
	int k=0;
	int [] ar=new int[6];
	for(int i=d;i<arr.length;i++) {
		ar[k]=arr[i];
		k++;
	}
	for(int i=0;i<d;i++) {
		ar[k]=arr[i];
		k++;
	}
	System.out.println(Arrays.toString(ar));
}
}
