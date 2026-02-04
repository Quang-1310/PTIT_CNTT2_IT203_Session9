package BTTH;

public class Developer extends Employee{

    public Developer(String employeeName, double employeeSalary){
        super(employeeName, employeeSalary);
    }

    @Override
    double getSalary(){
        return super.getSalary() + (super.getSalary() * 0.2);
    }

    @Override
    double getSalary(int bonus){
        return super.getSalary(bonus);
    }
}
