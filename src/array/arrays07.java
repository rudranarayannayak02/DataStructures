package array;

public class arrays07 {
	public static void main(String[] args) {
		int []d= {2,4,6,8,10,1};
		System.out.println(average(d));
	}
  public static double average(int[] d) {
	  double sum=0;
	  for(int i=0;i<d.length;i++) {
		  sum=sum+d[i];
	  }
	  return sum/d.length-1;
  }
  
}
