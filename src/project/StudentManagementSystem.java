package project;

	import java.util.*;

	class Student {
	    int id;
	    String name;
	    int age;

	    Student(int id, String name, int age) {
	        this.id = id;
	        this.name = name;
	        this.age = age;
	    }

	    void display() {
	        System.out.println("ID: " + id + ", Name: " + name + ", Age: " + age);
	    }
	}

	public class StudentManagementSystem {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        ArrayList<Student> students = new ArrayList<>();

	        while (true) {
	            System.out.println("\n===== Student Management Menu =====");
	            System.out.println("1. Add Student");
	            System.out.println("2. View All Students");
	            System.out.println("3. Search Student by ID");
	            System.out.println("4. Delete Student by ID");
	            System.out.println("5. Exit");
	            System.out.print("Choose option: ");
	            int choice = sc.nextInt();

	            switch (choice) {
	                case 1:
	                    System.out.print("Enter ID: ");
	                    int id = sc.nextInt();
	                    sc.nextLine(); // consume newline
	                    System.out.print("Enter Name: ");
	                    String name = sc.nextLine();
	                    System.out.print("Enter Age: ");
	                    int age = sc.nextInt();
	                    students.add(new Student(id, name, age));
	                    System.out.println("Student added successfully.");
	                    break;

	                case 2:
	                    for (Student s : students) {
	                        s.display();
	                    }
	                    break;

	                case 3:
	                    System.out.print("Enter ID to search: ");
	                    int searchId = sc.nextInt();
	                    boolean found = false;
	                    for (Student s : students) {
	                        if (s.id == searchId) {
	                            s.display();
	                            found = true;
	                            break;
	                        }
	                    }
	                    if (!found)
	                        System.out.println("Student not found.");
	                    break;

	                case 4:
	                    System.out.print("Enter ID to delete: ");
	                    int deleteId = sc.nextInt();
	                    students.removeIf(s -> s.id == deleteId);
	                    System.out.println("If ID existed, student was deleted.");
	                    break;

	                case 5:
	                    System.out.println("Exiting...");
	                    System.exit(0);

	                default:
	                    System.out.println("Invalid option. Try again.");
	            }
	        }
	    
	}

}
