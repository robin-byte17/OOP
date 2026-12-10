package week_2_classes_and_objects;

public class Students {
    static String name;
    String course;
    String email;
    String ID;
    Students(String name, String course, String email, String ID){
        Students.name = name;
        this.course = course;
        this.email = email;
        this.ID = ID;
    }
    void getDetails(){
        System.out.println(Students.name);
        System.out.println(this.course);
        System.out.println(this.email);
        System.out.println(this.ID);
    }
}
