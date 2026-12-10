package week_2_classes_and_objects;

public class Main{
    public static void main(String[] args) {
        Students students = new Students("John Doe", "Computer Science", "john.doe@example.com", "STU001");

        System.out.println(Students.name);
        System.out.println(students.course);
        System.out.println(students.email);
        System.out.println(students.ID);

    }

}

