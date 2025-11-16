public class Circle extends Shape{
    double radius;
    public Circle(String shapeName,double radius){
        super(shapeName);
        this.radius = radius;
    }
    public double CircleArea(){
        return Math.PI *radius * radius;
    }
    public void DisplayCircleInfo(){
        DisplayInfo();
        System.out.println("Radius: " + CircleArea());
    }
    
}
