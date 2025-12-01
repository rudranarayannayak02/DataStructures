package DSA_IN_STRING;

public class PrintAllSubString {
  public static void main(String[] args) {
	String s="gopi";
	int l= s.length();
	for(int i=0;i<l;i++) {
		for(int j=i+1;j<=l;j++) {
			System.out.println(s.substring(i,j));
		}
		
	}
}
}
