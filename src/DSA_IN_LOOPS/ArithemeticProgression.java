package DSA_IN_LOOPS;

import java.util.Scanner;

public class ArithemeticProgression {
  public static void main(String[] args) {
	  Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of term :");
		int n=sc.nextInt();
		for(int i=2;i<=3*n-1;i+=3) {
			System.out.println(i);
		}
}
}
