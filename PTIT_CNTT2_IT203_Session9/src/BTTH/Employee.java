package BTTH;

public class Employee {
    private String employeeName;
    private double employeeSalary;

    public Employee(String employeeName, double employeeSalary){
        setEmployeeName(employeeName);
        setEmployeeSalary(employeeSalary);
    }

    double getSalary(){
        return getEmployeeSalary();
    }

    double getSalary(int bonus){
        return getEmployeeSalary() + bonus;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public double getEmployeeSalary() {
        return employeeSalary;
    }

    public void setEmployeeSalary(double employeeSalary) {
        this.employeeSalary = employeeSalary;
    }

    public static void main(String[] args) {
        Employee e = new Manager("Quang", 1000);
        System.out.printf("Manager: %s - Lương: %.1f\n", e.getEmployeeName(), e.getSalary());

        Employee e2 = new Developer("Hưng", 1000);
        System.out.printf("Developer: %s - Lương: %.1f", e2.getEmployeeName(), e2.getSalary(500));
    }
}
