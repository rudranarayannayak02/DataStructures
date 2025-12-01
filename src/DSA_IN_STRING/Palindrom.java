package DSA_IN_STRING;

public class Palindrom {
   public static void main(String[] args) {
	String a="namalkn";
	int i=0,j=a.length()-1;
	boolean isPalin=true;
	while(i<=j) {
		
		if(a.charAt(i)!=a.charAt(j)) {
			isPalin=false;
			 System.out.println("not palindrom");
			 
			 break;
		}
		
		i++;
		j--;
	}
	     if(isPalin)System.out.println("palindrom");
}
}
