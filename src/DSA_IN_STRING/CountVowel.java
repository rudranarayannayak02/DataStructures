package DSA_IN_STRING;

public class CountVowel {
  public static void main(String[] args) {
	String s="Rudra imortant ae";
	int k=0;
	for(int i=0;i<s.length();i++) {
		 char c=s.charAt(i);
		if(c =='a'|| c=='e'|| c=='i'|| c=='o'||c=='u') {
			k++;
		}
	}
	System.out.println(k);
}
}
