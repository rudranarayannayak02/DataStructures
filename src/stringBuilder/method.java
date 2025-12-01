package stringBuilder;

public class method {
public static void main(String[] args) {
	StringBuilder sb= new StringBuilder();
	sb.append("rudra            ");
	System.out.println(sb.length());
	System.out.println(sb.capacity());
	
	StringBuilder s= new StringBuilder("xyz");
	s.append("rudra");
	s.append("rudranarayannayak");
	System.out.println(s.length());
	System.out.println(s.capacity());
	
	StringBuilder b= new StringBuilder(20);
	b.append("123456789123456789122");
	b.append("234");
	b.append("234678909876543234b");
	System.out.println(b.length());
	System.out.println(b.capacity());
	
}
}
