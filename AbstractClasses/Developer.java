package AbstractClasses;

import inheritance.Employee;

public class Developer extends Employee {

    private double salary;

    public Developer(int Id, String name, double salary) {
        super(Id, name);
        this.salary = salary;
    }

    public void calculateAnnualSalary() {
        int bonus = 100000;
        System.out.println((bonus + salary) + " LPA");
    }
}
