public class AreaCalculator {
    // Method to calculate the area of a Circle
     public double calculateArea(double radius){
        return Math.PI * radius * radius;
     }
     // Method to calculate the area of a Rectangle
    public double calculateArea(double length, double width){
        return length * width;
     }
    // Method to calculate the area of a Triangle
    public double calculateArea(double base, double height, boolean isTriangle){
        return 0.5 * base * height;
     }
     public static void main(String [] args ){
        AreaCalculator areacal=new AreaCalculator();
        System.out.println("Area of Circle with radius 5.5: " + areacal.calculateArea(5.5));
        System.out.println("Area of Rectangle with length 12.5 and width 7.8: " + areacal.calculateArea(12.5, 7.8));
        System.out.println("Area of Triangle with base 4.0 and height 6.0: " + areacal.calculateArea(4.0, 6.0, true));
     }
}
