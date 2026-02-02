package studlib;

public class Student{
	private String name;
	private String address;
	private int numCourses = 0;
	private String courses[] = new String[30];
	private int grades[] = new int[30];

	public Student(String name, String address){
		this.name = name;
		this.address = address;
	}

	public String getName(){
		return name;
	}

	public String getAddress(){
		return address;
	}

	public void setAddress(String address){
		this.address = address;
	}

	public void addCourseGrade(String course, int grade){
		courses[numCourses] = course;
        grades[numCourses] = grade;
        numCourses++;
	}

	public void printGrades(){
		System.out.println("Name: "+name);
		for (int i = 0; i < numCourses; i++) {
            System.out.print(courses[i] + ":" + grades[i]);
            if (i < numCourses - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
	}

	public double getAverageGrade(){
		 int sum = 0;

        for (int i = 0; i < numCourses; i++) {
            sum = sum + grades[i];
        }

        return (double) sum / numCourses;
	}
}