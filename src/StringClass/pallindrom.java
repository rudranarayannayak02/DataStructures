package StringClass;

public class pallindrom {
  public static void main(String[] args) {
	String s="Naman";
	int i=0, j=s.length()-1;
	while(i<j) {
		if(!(s.charAt(i)==s.charAt(j))){
			return false;
			i++;
		}
	}
}
}
