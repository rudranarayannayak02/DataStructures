package array;

public class MinMax {
	public static void main(String[] args) {
		int []ar= {1,2,3,4,5,6};
		int smallest=ar[0];
		int largest=ar[0];
		for(int i=0;i<ar.length;i++) {
			if(ar[i]<smallest) {
				smallest=ar[i];
			}
			if(ar[i]>largest) {
				largest=ar[i];
			}
		}
		System.out.println(smallest);
		System.out.println(largest);
	}

}
