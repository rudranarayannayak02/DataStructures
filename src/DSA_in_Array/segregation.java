package DSA_in_Array;

import java.util.Arrays;

public class segregation {
public static void main(String[] args) {
	int[]arr= {0,1,1,1,0,1,0,1};
	int noz=0;
	for(int e:arr) {
		if(e==0)noz++;
	}
	for(int i=0;i<noz;i++) {
		 arr[i]=0;
	}
	for(int i=noz;i<arr.length;i++) {
		arr[i]=1;
	}
	System.out.println(Arrays.toString(arr));
}   
}
