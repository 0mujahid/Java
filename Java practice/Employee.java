public class Employee extends Person{

    double salary;

    public Employee(String name, int age,double salary) {
        super(name, age);
        this.salary = salary;
        
    }
    public void DisplayEmployeeInfo(){
        DisplayInfo();
        System.out.println("Salary: " + salary);
    }
    
}
