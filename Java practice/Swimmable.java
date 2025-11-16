interface Flyable {
    void fly();
    
}
public interface Swimmable {
    void swim();
    
}
class Duck implements Flyable,Swimmable{
    public void fly(){
        System.out.println("Duck is flying");
    }
    public void swim(){
        System.out.println("Duck is swimming");
    }
    public static void main(String[] args) {
        Duck daffy = new Duck();
        System.out.println("Duck Actions:");
        daffy.fly();
        daffy.swim();
    }
}
