package Ex5;

public class OfficeEmployee extends Employee{
    public OfficeEmployee(String fullName, double salary) {
        super(fullName, salary);
    }

    @Override
    public double calculateSalary(){
        return super.calculateSalary() + 500;
    }
}
