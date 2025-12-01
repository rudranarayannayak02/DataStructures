package praticeQue;

public class DU extends university {
	int b,g;
	DU(int b,int g){
		this.b=b;
		this.g=g;
	}
	@Override
	public int student() {
		return b+g;
	}
	
	

}
