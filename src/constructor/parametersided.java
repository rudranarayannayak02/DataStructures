package constructor;

public class parametersided {
   int k=30;
   public void d1() {
	   int k=10;
	   System.out.println(k);
	   System.out.println(k);
   }
    public static void main(String[] args) {
		parametersided p=new parametersided();
		p.d1();
	}
}
