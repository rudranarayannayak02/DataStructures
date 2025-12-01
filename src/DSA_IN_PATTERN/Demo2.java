package DSA_IN_PATTERN;

public class Demo2 {
  public static void main(String[] args) {
	int r=5;
	for(int i=1;i<=r;i++) {
		int m=(r/2)+1;
		for(int j=1;j<=r;j++) {
		if(i==m||j==m) {
			System.out.print("* ");
		}
		else {
			System.out.print("  ");
		}
		}
		 System.out.println();
		}
	 
}
}
