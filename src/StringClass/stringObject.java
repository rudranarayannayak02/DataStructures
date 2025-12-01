package StringClass;

public class stringObject {

	public static void main(String[] args) {
		String s="hello";
		String s1="hello";
		String s3="Hello";
		System.out.println(s1==s);
		System.out.println(s.hashCode());
		System.out.println(s1.hashCode());
		System.out.println(s3.hashCode());
	}
}
