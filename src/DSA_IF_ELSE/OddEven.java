package DSA_IF_ELSE;

import java.util.Scanner;

public class OddEven {
  public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number to check");
	int n=sc.nextInt();
	
	if(n%2==0){
		System.out.println(n+" "+"is a Even number");
	}
	else {
		System.out.println(n+" "+"is a odd number");
	}
}
}
