package comparableComparator;

public class Emp implements Comparable<Emp>{
	@Override
	public int compareTo(Emp e) {
		return (int)(this.salary-e.salary);
	}
   private int id;
   private String name;
   private Double salary;
   public Emp(int id, String name, Double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

   
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public Double getSalary() {
	return salary;
}
@Override
public String toString() {
	return "Emp [id=" + id + ", name=" + name + ", salary=" + salary + "]";
}
public void setSalary(Double salary) {
	this.salary = salary;
}

}
