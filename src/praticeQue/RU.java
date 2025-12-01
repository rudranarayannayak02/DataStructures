package praticeQue;

public class RU extends university {
	   int b,g;
		RU(int b,int g){
			this.b=b;
			this.g=g;
		}
		@Override
		public int student() {
			return b+g;
		}
		

}
