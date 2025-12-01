package StringClass;

import java.util.Arrays;

public class stringMethod {
	public static void main(String[] args) {
		String s="rudraa";
		String n="nayka";
		String l="      abcd     ";
		String g= s.toUpperCase();
		String m=l.trim();
		String a= s.concat(n);
		String b= s.replace('a','m');
		
		System.out.println(s.length());
		
		System.out.println(l.length());
		
		System.out.println(g);
		
		System.out.println(g.toLowerCase());
		
		System.out.println(m.length());
		
		System.out.println(a);
		System.out.println(b);
		System.out.println(n.charAt(3));
		System.out.println(n.isEmpty());
		System.out.println(n.contains("nayak"));
		System.out.println(n.startsWith(a));
		System.out.println(s.startsWith("u"));
		System.out.println();
		System.out.println();
		System.out.println();
		
		System.out.println(n.indexOf('a',3));
		char[]ch=s.toCharArray();
		System.out.println(Arrays.toString(ch));
		

	}

}
