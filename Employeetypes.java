class Employee {

    String name;
    double salary;

    // constructor
    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    // method
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}
