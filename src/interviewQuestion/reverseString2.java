// write a java program to reverse a string without using any method

package interviewQuestion;

public class reverseString2 {
  public static void main(String[] args) {
	String str="rudraaan";
	String st="";
	for(int i=str.length()-1;i>=0;i--) {
		 st=st+ str.charAt(i);
	}
	System.out.println(st);
}
}
