public class Constructor {
    private String name;
    private int age;
    private String city;

    // defoult constructor
    public Constructor() {
        this.name = "Unknown";
        this.age = 0;
        this.city = "Unknown";
    }
    // parameterized constructor
    public Constructor(String name, int age, String city){
        this.name = name;
        this.age = age;
        this.city = city;
    }
    public void DisplayInfo(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("City: " + city);
    }
    public static void main(String [] args){
        Constructor person1 = new Constructor();
        Constructor person2 = new Constructor("Abdullah Al Mujahid",24,"Dhaka");
        person1.DisplayInfo();
        System.out.println();
        person2.DisplayInfo();
        

    }
}
