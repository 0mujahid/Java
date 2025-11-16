public class Manager extends Employee{
    String department;

    public Manager(String name, int age, double salary, String department){
        super(name, age, salary);
        this.department = department;
    }
    public void DisplayManagerInfo(){
        DisplayEmployeeInfo();
        System.out.println("Department: " + department);
    }
    public static void main(String [] args){
        Manager m1 = new Manager("Mujahid",24,500000,"IT");
        m1.DisplayManagerInfo();

    }
} 
    

