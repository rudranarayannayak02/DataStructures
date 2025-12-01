package DSA_in_Array;

public class ArrayBasic {
    public static void main(String[] args) {
		int []x= {3,5,23,46,34,123};
		System.out.println(x);
		
		//to print 46(indexing)
		System.out.println(x[3]);
		
		// update
		// Array is muttable
		x[3]=47;
		System.out.println(x[3]);
		
		//Array declear in 2 ways
		
		int[]arr= new int[4];
		arr[0]=23;
		arr[1]=12;
		arr[2]=122;
		arr[3]=34;
		
	}
}
