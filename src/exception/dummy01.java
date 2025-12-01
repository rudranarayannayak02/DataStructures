package exception;

public class dummy01 {
	public static void main(String[] args){
		try {
			System.out.println(7/0);
		}
		
		catch(ArithmeticException e) {
			//System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

}
