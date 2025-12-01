package DSA_IN_LOOPS;

import java.util.Scanner;

public class GeometricProgression {
   public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter the term : ");
	int n=sc.nextInt();
	int a=1;
	int r=2;
	for(int i=1;i<=n;i++) {
		System.out.println(a);
		  a=a*r;
		
	}
}
}
