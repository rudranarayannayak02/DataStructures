package DSA_in_Array;

import javax.management.openmbean.OpenMBeanAttributeInfo;

public class twoSum {
  public static void main(String[] args) {
	int[]arr= {1,4,6,9,3,4};
	int target=12;
	for(int i=0;i<arr.length-1;i++) {
		for(int j=i+1;j<arr.length;j++) {
			if(arr[i]+arr[j]==target) {
				System.out.println("exist"+arr[i]+arr[j]);
				System.out.println("Indices: " + i + ", " + j);
			}
		}
	}
}
}