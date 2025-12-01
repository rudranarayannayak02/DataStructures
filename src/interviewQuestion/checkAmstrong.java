package interviewQuestion;
public class checkAmstrong {
   public static void main(String[] args) {
	
	System.out.println("Enter a number");
	
	int num=153;
	int original=num;
	int result=0;
	while(num>0) {
		int digit=num%10;
		result= result+digit*digit*digit;
		num=num/10;
	}
	if(original==result) {
		System.out.println("amstrong");
	}
	else {System.out.println("na");}
}
}
