package DSA_in_Array;

public class secondLargest {
   public static void main(String[] args) {
	int []arr= {2,5,9,34,13,0};
	int max=Integer.MIN_VALUE;
	int sm=Integer.MIN_VALUE;
	for(int i=0;i<arr.length;i++) {
		if(max<arr[i]) {
			max=arr[i];
			}
	}
	for(int i=0;i<arr.length;i++) {
		if(arr[i]!= max && sm<arr[i]) {
			sm=arr[i];
		}
	}
	System.out.println(max);
	System.out.println(sm);
}
}
