package DSA_IN_PATTERN;

import java.util.Scanner;

public class Bridge {
  public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of row :");
		int n=sc.nextInt();
		for(int j=1;j<=n*2-1;j++) {
			System.out.print("* ");
		}
		   System.out.println();
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n-i;j++) {
				System.out.print("* ");
			}
			for(int j=1;j<=2*i-1;j++) {
				System.out.print("  ");
			}
			for(int j=1;j<=n-i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}

}
}
