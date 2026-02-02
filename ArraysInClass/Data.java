class Patient{
	private int id; 
	private String name;
	private int tablet[];

	Patient(int id, String name, int[] tablet){
		this.id = id;
		this.name = name;
		this.tablet = tablet;
	}

	Patient(int id, String name){
		this.id = id;
		this.name = name;
	}

	Patient(String name){
		this.name = name;
	}

	String getName(){
		return name;
	}

	void setTablets(int tablet[]){
		this.tablet = tablet;
	}

	int[] getTablets(){
		return tablet;
	}

	void printDetails(){
		System.out.println("ID: "+id);
		System.out.println("Name: "+name);
		System.out.println("Tablets: ");
		if(tablet != null){
			for(int tab: tablet){
				System.out.println(tab + " ");
			}
		}
	}
}

class Data{
	public static void main(String[] args) {
		int arr[] = {100,150,122};
		Patient p1 = new Patient(11,"Ramesh",arr);

		Patient p2 = new Patient(22, "Mangesh");

		Patient p3 = new Patient("Samruddhi");
		// p3.setTablets(arr);

		int arr1[] = {120,150,200};
		p2.setTablets(arr1);

		p1.printDetails();
		p2.printDetails();
		p3.printDetails();
	}
}