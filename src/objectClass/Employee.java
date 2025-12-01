package objectClass;

public class Employee {
	String name;
	int id;
	int salary;
	
	Employee(String name, int id, int salary){
		this.name=name;
		this.id=id;
		this.salary=salary;
   }
	public boolean equals(Object o) {
		Employee e= (Employee) o;
		return this.name==e.name && this.id==e.id && this.salary==e.salary ;
	}
	
	public static void main(String[] args) {
		Employee e=new Employee("Rudra",223,3400);
		Employee e1=new Employee("Amit",224,3500);
		Employee e2=new Employee("Rudra",223,3400);
		Employee e3=e1;
		System.out.println(e3.equals(e));
	}
	
}