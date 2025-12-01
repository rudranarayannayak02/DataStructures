package praticeQue;
//creat a class student, store  roolno , name ,marks, calculate grade of students based on obtain marks

public class student {
	String name;
    int roolNo;
    int marks;
    student(int marks,int roolNo, String name){
    	this.name=name;
    	this.roolNo=roolNo;
    	this.marks=marks;
    }
    
    public char gradeCalculate() {
    	if(marks>=90) {
    		return 'A';
    	}
    	else if(marks>=70){
    		return 'B';
    	}
    	else if(marks>=50){
    		return 'C';
    	}
    	else {
    		return 'E';
    	}
    }
    	public void display() {
    		System.out.println("RollNo: "+ roolNo);
    		System.out.println("Name: " + name);
    		System.out.println("Marks: " + marks);
    		System.out.println("grade :"+ gradeCalculate());
    	}
    	
    	public static void main(String[]args) {
    		student s1=new student(68,30,"rudra");
    		s1.display();
    		student s2=new student(92,13,"abhipsa");
    		s2.display();
    	}
    		
     

}
