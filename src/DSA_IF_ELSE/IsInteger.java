package DSA_IF_ELSE;

import java.util.Scanner;

public class IsInteger {
	 public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		double n= sc.nextDouble();
	    int x= (int)n;
	    if(n-x==0) {
	    	System.out.println(n+" is a integer number");
	    }
	    else {
	    	System.out.println(n+" is not a integer number");
	    }
	}
	}
