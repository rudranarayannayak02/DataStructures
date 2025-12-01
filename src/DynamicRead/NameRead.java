//print your full name with the help of scanner class

package DynamicRead;

import java.util.Scanner;

public class NameRead {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter Your Name :");
		
	   //first name
		String a=sc.next();
		System.out.println("Name is : " + a);
		sc.nextLine();
		
		System.out.println("enter your full name:");
		//full name
		String ab=sc.nextLine();
		System.out.println("Full name is :"+ ab);
		
	}

}
