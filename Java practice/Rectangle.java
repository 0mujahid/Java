public class Rectangle {
    // Attributes
    private double length;
    private double width;
    public Rectangle(double length,double width){
        this.length = length;
        this.width = width;
    }
    public double CalculatArea(){
        return length * width;
    }
    public void Display(){
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Area: " + CalculatArea());
    }
    public static void main(String [] args){
        Rectangle rec = new Rectangle(12.5,7.8);
        rec.Display();
    }

}