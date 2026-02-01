class Person{
	String name;
	char gender;
	int age;
	String profession;

	void displayPersonfeatures(){
		System.out.println("Name: "+name);
		System.out.println("Gender: " + gender);
		System.out.println("Age: "+ age);
		System.out.println("Profession: "+ profession);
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
		Person p1 = new Person();

		p1.displayPersonfeatures();

		p1.name = "Samruddhi";
		p1.gender = 'F';
		p1.age = 22;
		p1.profession = "Engineer";

		p1.displayPersonfeatures();
		System.out.println(p1.getAge());
	}
}