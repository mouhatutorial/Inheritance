class Employee {
    String name;
    double salary;

    void setEmployee(String n, double s) {
        name = n;
        salary = s;
    }
}

class Manager extends Employee {
    double bonus;

    void setManager(double b) {
        bonus = b;
    }

    void totalSalary() {
        System.out.println("Manager Total Salary: " + (salary + bonus));
    }
}

class Developer extends Employee {
    double overtimePay;

    void setDeveloper(double o) {
        overtimePay = o;
    }

    void totalSalary() {
        System.out.println("Developer Total Salary: " + (salary + overtimePay));
    }
}

public class Test4 {
    public static void main(String[] args) {
        Manager m = new Manager();
        m.setEmployee("Amit", 50000);
        m.setManager(10000);
        m.totalSalary();

        Developer d = new Developer();
        d.setEmployee("Raj", 40000);
        d.setDeveloper(8000);
        d.totalSalary();
    }
}