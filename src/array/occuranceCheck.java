package array;
// wap to check occurance of each element
public class occuranceCheck {
   public static void main(String[] args) {
	   int []c= {2,3,4,2,1,3};
	   for( int i=0; i<c.length-1;i++) {
		   int count=1;
		   
		   if(c[i]==8){
			   continue;
		   		}
		   for(int j=i+1;j<c.length;j++) {
			   	if(c[i]==c[j]) {
			   		c[j]=8;
			   		count ++;
			   		}
		   		}
		   	System.out.println(c[i]+ "freq :" +count);
		 }
	   }
	
}

