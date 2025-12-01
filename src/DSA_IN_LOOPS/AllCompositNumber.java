package DSA_IN_LOOPS;

public class AllCompositNumber {
  public static void main(String[] args) {
	for (int n=2;n<=100;n++) {
		for(int i=2;i<=n-1;i++) {
			if(n%2==0) {
				System.out.println(n);
				break;
			}
		}
	}
}
}
