package array;

public class array05 {
	public static void main(String[] args) {
		int []s= {5,20,10,6,4,0};
		int e=6;
	 System.out.println(m1(s,e));
	}
     public static boolean m1(int[]s,int e) {
    	 for(int i=0;i<s.length;i++) {
    		 if(s[i]==e) {
    			 return true;
    		 }
    	 }
		return false;
    	 
     }
}
