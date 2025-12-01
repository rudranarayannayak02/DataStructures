package praticeQue;

public class PU extends university {
	    int b,g,o;
		PU(int b,int g,int o){
			this.b=b;
			this.g=g;
			this.o=o;
		}
		@Override
		public int student() {
			return b+g+o;
		}
		

}
