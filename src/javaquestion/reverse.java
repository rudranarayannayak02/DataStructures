package javaquestion;

public class reverse {
	public static void main(String[] args) {
		int number=573575463;
		int r=0;
		while(number>0) {
			int digit=number%10;
			r=r*10+digit;
			 number=number/10;
			}
		while(r>0) {
			int res=r%10;
			System.out.println(res);
			r=r/10;
		}
	}

}
    

