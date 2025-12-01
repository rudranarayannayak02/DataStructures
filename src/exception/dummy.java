package exception;

public class dummy {
	public static void main(String[] args) {
		int []ar= {1,2,3};
		try {
			for(int i=0;i<=ar.length;i++) {
			System.out.println(ar[i]);
		}}
		catch(ArrayIndexOutOfBoundsException e) {
			
		
			System.out.println("no of index is not match");
	}

}}
