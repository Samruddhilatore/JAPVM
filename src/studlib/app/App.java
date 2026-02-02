package studlib.app;

import studlib.Student;

public class App {

    public static void main(String[] args) {

        Student s1 = new Student("Samruddhi", "Pune");

        s1.addCourseGrade("Java", 80);
        s1.addCourseGrade("Python", 75);
        s1.addCourseGrade("DBMS", 90);
        System.out.println("Name: " + s1.getName());
        System.out.println("Address: " + s1.getAddress());
        s1.printGrades();
        System.out.println("Average: " + s1.getAverageGrade());
    }
}
