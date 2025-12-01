package StringClass;

public class stringConstructor {
	public static void main(String[] args) {
		String s1= "Rudra";
		String s2="rudra";
		String s3= new String ("rudra");
		String s4=s1;
		
		System.out.println(s1==s2);
		System.out.println(s3==s2);
		System.out.println(s4==s1);
		System.out.println(s2.equals(s3));
	}

}
