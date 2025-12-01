package DSA_IN_LOOPS;

import java.util.Scanner;
public class PrimeNumber {
   public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the number : ");
	int n= sc.nextInt();
	if(n==1) {System.out.println(n+" is a special number");}
	for(int i=2;i<=n-1;i++) {
		if(n%i ==0) {
			System.out.println(n+" it is not a prime number");
			break;
		}
		else {
			System.out.println(n+" is a prime number");
			break;
		}
	}
}
}
