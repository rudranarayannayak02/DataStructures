package DSA_IN_LOOPS;

import java.util.Scanner;

public class Pattern {
  public static void main(String[] args) {
	  Scanner sc = new Scanner(System.in);
      System.out.print("Enter n: ");
      int n = sc.nextInt();
      int start=1;
      int end=n;
      while(start<=end) {
    	  System.out.println(start+" ");
    	  start++;
    	  if(start<=end) {
    		  System.out.println(end+" ");
    		  end--;
    	  }
      }
      
  }}
