public class Student {
    private String name;
    private int age;
    private String studentId;

    public Student(String name, int age, String studentId) {
        this.name = name;
        this.age = age;
        this.studentId = studentId;
    }
 public void DisplayInfo(){
    System.out.println("Name:" +name);
    System.out.println("Age:" +age);
    System.out.println("Student ID:" +studentId);
 }
 public static void main(String [] args){
    Student s1 = new Student("Abdullah Al Mujahid",24, "232-35-508");
    s1.DisplayInfo();
 }
    
}
