package stringBuilder;

public class reverseString {
	public static void main(String[] args) {
		StringBuilder s= new StringBuilder("corejava");
		for(int i=0;i<s.length()/2;i++) {
		   char first=s.charAt(i);
		   char last=s.charAt(s.length()-1-i);
		   s.setCharAt(i, last);
		   s.setCharAt(s.);
		   System.out.println(s);
		}
	}

}
