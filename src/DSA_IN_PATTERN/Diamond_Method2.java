package DSA_IN_PATTERN;

import java.util.Scanner;

public class Diamond_Method2 {
  public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of row :");
		int n=sc.nextInt();
		int nsp=n-1;
		int nst=1;
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=nsp;j++) {
				System.out.print("  ");
			}
		    for(int j=1;j<=nst;j++) {
			  System.out.print("* ");
		  }
		    nst+=2;
		    nsp--;
		    System.out.println();
		}
		   nst=2*n-3;
		   nsp=1;
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=nsp;j++) {
				System.out.print("  ");
			}
		    for(int j=1;j<=nst;j++) {
			  System.out.print("* ");
		  }
		    nst-=2;
		    nsp++;
		    System.out.println();
		}
		
}
}
