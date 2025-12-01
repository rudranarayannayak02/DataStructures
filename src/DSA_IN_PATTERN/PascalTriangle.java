package DSA_IN_PATTERN;

public class PascalTriangle {
	
	    public static void main(String[] args)
	    {
	       int rows=5;
	       for(int i=1;i<=rows;i++) {
	    	   int x=1;
	    	   //for space
	    	   for(int j=1;j<=rows-i;j++) {
	    		   System.out.print(" ");
	    	   }
	    	   //for number
	    	   for(int k=1;k<=i;k++) {
	    		   System.out.print(x+" "); 
	    		   x=x*(i-k)/k;
	    	   }
	    	   System.out.println();
	    	   
	    	   
	       }
	}
}

