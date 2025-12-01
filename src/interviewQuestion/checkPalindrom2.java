package interviewQuestion;

public class checkPalindrom2 {
 public static void main(String[] args) {
	String str="naman";
	int i=0, j=str.length()-1;
	boolean ispalindrom=true;
	while(i<j) {
		if(str.charAt(i)!=str.charAt(j)) {
			 ispalindrom=false;
			 break;
		}
		i++;
		j--;
		} 
	if(ispalindrom==true) {
		System.out.println("palindrom");
	}
	else {
		System.out.println("not palindrom");
	}
	   
}
}
