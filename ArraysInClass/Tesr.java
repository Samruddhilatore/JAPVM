import java.util.Scanner;

class Employee{
	private int id;
	private String name;
	private double salary;

	Employee(){ }

	Employee(int id, String name, double salary){
		this.id=id;
		this.name=name;
		this.salary = salary;
	}

	int getId(){return id;}
	String getName(){return name;}
	double getSalary(){return salary;}

	void setId(int id){ this.id = id;}
	void setName(String name){ this.name = name;}
	void setSalary(double salary){ this.salary = salary;}

	void empDetails(){
		System.out.println("Id: "+id);
		System.out.println("Name: "+name);
		System.out.println("Salary: "+salary);
	}
}

class Tesr{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number of employees: ");
		int size = sc.nextInt();

		Employee empList[] = new Employee[size];

		for(int i = 0;i < empList.length;i++){
			System.out.println("Enter Id: ");
			int id = sc.nextInt();

			sc.nextLine();
			System.out.println("Enter Name: ");
			String name = sc.nextLine();

			System.out.println("Enter Salary: ");
			double salary = sc.nextDouble();

			empList[i] = new Employee(id,name, salary);
		}

		for(Employee emp:empList){
			System.out.println("========================");
			emp.empDetails();
		}


	}
}