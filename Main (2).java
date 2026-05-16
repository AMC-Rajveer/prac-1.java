/*
public class Person {
    private String name;
    private int age;
    
    public Person(String name, int age) {
    thi
    }
}

public class Student extends Person {
    private String major;
    
    public Student(String name, int age, String major) {
    super(name, age);
    this.major = major;
    }
    
    public String getMajor() {
    return major;
    }
}

public class Main {
    public static void main(String[] args) {
    Student student = new Student("Alice", 20, "Computer Science");
    System.out.println("Name: " + student.getName())
    System.out.println("Age: " + student.getName())
    System.out.println("Major: " + student.getName())
    }
}

*/


class Course {
    String title;
    
    
    Course(String title) {
        this.title = title;
    }
    
    
    
    void getAccess() {
        System.out.println("Access granted to course: " + title);
    }
}

class PremiumCourse extends Course {
    
    PremiumCourse(String title) {
        
        super(title);
    }
    
    void getAccess() {
        System.out.println("Premium access granted to course: " + title);
    }
}


public class Main {
    public static void main(String[] args) {
        Course c1 = new Course("Java Fundamentals");
        PremiumCourse c2 = new PremiumCourse("Advance Java");
        
        c1.getAccess();
        c2.getAccess();
    }
}



































