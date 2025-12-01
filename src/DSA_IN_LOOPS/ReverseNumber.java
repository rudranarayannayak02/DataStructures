package DSA_IN_LOOPS;

import java.util.Scanner;

public class ReverseNumber {
  public static void main(String[] args) {
	  Scanner sc=new Scanner(System.in);
	  System.out.println("Enter The Number : ");
	  int n=sc.nextInt();
	  int rn=0;
	  while(n>0) {
		  rn*=10;
		  int digit=n%10;
		   rn+=digit;
		   n=n/10;
	  }
	  System.out.println(rn);
}
}
