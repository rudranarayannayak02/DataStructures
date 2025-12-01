package StringClass;

public class dummy {
	public static void main(String[] args) {
		char[]ch= {'j','a','v','a'};
		String s= new String(ch);
		System.out.println(s);
		
		String s1="rudra";
		String s2= new String(s1);
		System.out.println(s2);
		
		String s3= s+s2;
		System.out.println(s3);
	}

}
