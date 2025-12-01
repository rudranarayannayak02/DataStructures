package DSA_IF_ELSE;

import java.util.Scanner;

public class SidesOfTriangle {
  public static void main(String[] args) {
	  
	try (Scanner sc = new Scanner(System.in)) {
		System.out.println("Enter three positive integers:");
		  int a = sc.nextInt();
		  int b = sc.nextInt();
		  int c = sc.nextInt();
		  
		  // Check if all numbers are positive
		  if (a <= 0 || b <= 0 || c <= 0) {
		      System.out.println("All sides must be positive integers.");
		  } 
		  // Triangle inequality check
		  else if (a + b > c && b + c > a && c + a > b) {
		      System.out.println("Yes! They can form a triangle.");
		  } else {
		      System.out.println("No, they cannot form a triangle.");
		  }
	}
}
}
