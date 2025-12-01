package interfacee;

public interface JTyre {
	int i=10;

}
interface KTyre
{
	
int j=30;
}

public interface JKTyre extends JTyre,KTyre{
	public static void main(String[]args) {
		System.out.println(i+j);
	}
}


