public class Triangle extends Shape{

     double base;
     double height;
     public Triangle(String shapeName,double base,double height){
        super(shapeName);
        this.base = base;
        this.height = height;
     }
     public double TriangleArea(){
        return 0.5*base*height;
     }
        public void DisplayTriangleInfo(){
            DisplayInfo();
            System.out.println("Base: " + base);
            System.out.println("Height: " + height);
            System.out.println("Area: " + TriangleArea());
        }
        public static void main(String [] args){
            System.out.println("Shape Information");
            System.out.println("-------------------");
            
            Circle cr = new Circle("Circle",5.5);
            cr.DisplayCircleInfo();
            System.out.println();
            System.out.println("Shape Information");
            System.out.println("-------------------");
            Triangle tr = new Triangle("Triangle",4.0,6.0);
            tr.DisplayTriangleInfo();
        }
    
}
