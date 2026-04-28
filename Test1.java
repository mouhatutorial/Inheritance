class Person {
    String name;
    int age;

    void setPerson(String n, int a) {
        name = n;
        age = a;
    }
}

class Student extends Person {
    int rollNumber;
    double marks;

    void setStudent(int r, double m) {
        rollNumber = r;
        marks = m;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
    }
}

public class Test1 {
    public static void main(String[] args) {
        Student s = new Student();
        s.setPerson("Rahul", 20);
        s.setStudent(101, 85.5);
        s.display();
    }
}
