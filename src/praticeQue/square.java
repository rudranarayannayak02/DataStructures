package praticeQue;
//creat a class student roolno , name ,marks calculate grade of students based on obtain marks
//wrt a ajava program to find average of n number and print differrece between each number and average
//create a class university define its subclass du ,pu and ru and override its method to achive dynamic dispatching
//write down the difference between method overloading and method overriding
public class square extends shape {
	int side;
	square(int side){
		this.side=side;
	}
	@Override
	public double area() {
	 return side*side;	
	}
	@Override
	public double perimeter() {
		return 4*side;
	}

}

// is a relationship
// this, this()
// inheritence with respect to static members
// non-static member
// typecasting 
// up-casting
// down-casting

