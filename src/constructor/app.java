// constructor chaining using this()call statement
package constructor;

public class app{
	int k;
	String val;
	app(){
		System.out.println("no arg constructor");
	}
    app(int k){
    	System.out.println("parametersised constructor");
    }
    app(String val){
    	System.out.println("2nd parameterrised constructor");
    }
    public static void main(String[] args) {
		app a=new app(10);
		app a1=new app();
		app a2=new app("rudra");
	
	}
    
}
