package DSA_IF_ELSE;

import java.util.Scanner;

public class ProfitLoss {
  public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the Buying Price");
	double costPrice=sc.nextDouble();
	sc.nextLine();
	System.out.println("Enter the Selling Price");
	double sellPrice=sc.nextDouble();
	
	if(sellPrice>costPrice) {
		System.out.println(sellPrice-costPrice+" Profit");
	}
	else if(sellPrice<costPrice) {
		System.out.println(costPrice-sellPrice+" Loss");
	}
	else {
		System.out.println("No profit no loss");
	}
}
}
