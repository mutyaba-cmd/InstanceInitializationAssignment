class Employee {
    private static int counter = 0; // Static variable to generate unique IDs
    private int employeeId;         // Unique for each instance
    private String employeeName;    // Employee name

    // Instance Initialization Block (IIB)
    {
        counter++;
        employeeId = counter; // Assign a unique ID to each instance
        System.out.println("Instance Initialization Block executed for Employee " + employeeId);
    }

    // Constructor
    public Employee(String name) {
        this.employeeName = name;
        System.out.println("Constructor executed for " + employeeName);
    }

    // Getter methods
    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    // Main method
    public static void main(String[] args) {
        Employee emp1 = new Employee("Isaac");
        Employee emp2 = new Employee("Juliet");
        Employee emp3 = new Employee("Brian");

        System.out.println("\\n--- Employee Details ---");
        System.out.println("ID: " + emp1.getEmployeeId() + ", Name: " + emp1.getEmployeeName());
        System.out.println("ID: " + emp2.getEmployeeId() + ", Name: " + emp2.getEmployeeName());
        System.out.println("ID: " + emp3.getEmployeeId() + ", Name: " + emp3.getEmployeeName());
    }
}
