package Sorting;
import java.util.Arrays;
public class bubbleSort {
public static void main(String[] args) {
	int []ar= {5,2,9,1,5};
	int n= ar.length;
	for(int i=0;i<n-1;i++) {
		for(int j=0;j<n-i-1;j++) {
			if(ar[j]<ar[j+1]) {
				int temp=ar[j];
				ar[j]=ar[j+1];
				ar[j+1]=temp;
			}
		}
	}
	    System.out.println(Arrays.toString(ar));
}
}
