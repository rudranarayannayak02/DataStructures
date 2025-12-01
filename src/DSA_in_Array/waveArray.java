package DSA_in_Array;

import java.util.Arrays;

public class waveArray {
  public static void main(String[] args) {
	int[]arr= {1,2,4,5,6,8};
	int n=arr.length;
	int i=0;
	int j=i+1;
	for( i=0;i<=n-1;i+=2) {
		int temp=arr[i];
		arr[i]=arr[j];
		arr[j]=temp;
		j+=2;
	}
	System.out.println(Arrays.toString(arr));
}
}
