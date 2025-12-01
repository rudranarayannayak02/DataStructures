package exception;
class demo{
  public static void main(String[] args) {
	try {
		int[]a= {1,2,3};
		System.out.println(a[3]);
	}
	finally {
		System.out.println("prag terminated sucessfully");
	}
}
}
