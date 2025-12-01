package interviewQuestion;

public class checkPalindrom {
    public static void main(String[] args) {
		String str="naman";
		String reversed= new StringBuilder(str).reverse().toString();
		System.out.println(str.equals(reversed));
	}
}
