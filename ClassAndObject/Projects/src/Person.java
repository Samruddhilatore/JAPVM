class Person{
	String name;
	char gender;
	int age;
	String profession;

	void displayPeronfeatures(){
		System.out.println("Name"+name);
		System.out.println("Gender" + gender);
		System.out.println("Age"+ age);
		System.out.println("Profession"+ profession);
	}

	String getName(){
		return name;
	}

	int getAge(){
		return age;
	}
}

class App{
	public static void main(String[] args) {
		PersonFeatures p1 = new PersonFeatures();

		p1.displayPersonFeatures();

		p1.name = "Samruddhi";
		p1.gender = 'F';
		p1.age = 22;
		p1.profession = "Engineer";

		p1.displayPersonFeatures();
		System.out.println(p1.getAge);
	}
}