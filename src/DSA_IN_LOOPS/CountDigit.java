package DSA_IN_LOOPS;

public class CountDigit {
  public static void main(String[] args) {
	int count=0;
	int n =12345;
	while(n>0) {
		n=n/10;
		count++;
	}
	System.out.println(count);
}
}
