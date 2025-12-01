package harshad;

public class harshaNumber {
	public static boolean harshaNumber(int n) {
	int sum=0,n1=n;
	while(n>0) {
		sum=sum+n%10;
		n=n/10;
	}
	if(n1%sum==0)
		return true;
	else
		return false;
	
}
	
 public static void main(String[]args) {
	 
	 System.out.println(harshaNumber(12));
 }
}
	
