package BTTH;

public class Manager extends Employee{

    public Manager(String fullName, double salary){
        super(fullName, salary);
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
