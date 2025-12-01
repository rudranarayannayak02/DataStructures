package DSA_IF_ELSE;

import java.util.Scanner;

public class GreatestOfThreeNumber {
  public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter First Number");
	int a=sc.nextInt();
	System.out.println("Enter Second Number");
	int b=sc.nextInt();
	System.out.println("Enter Third Number");
	int c=sc.nextInt();
    if(a>b) {
       if(a>c) {
    	   System.out.println(a+" is gretest between them");
       }
       else {
    	   System.out.println(c +" is gretest number");
       }
     }
    else {
    	if(b>c) {
    		System.out.println(b +" is gretest");
    	}else {
        	System.out.println(c+" is gretest");
        }
      }
  }
  
}
