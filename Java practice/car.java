public class car extends Vehicle{
    int doors;
    public car(String brand, int year, int doors){
        super(brand,year);
        this.doors = doors;
    }
    public void DisplaycarInfo(){
        DisplayInfo();
        System.out.println("Doors: " + doors);
    }
    public static void main(String [] args){
        car mycar = new car("BMW", 1799, 4);
        mycar.DisplaycarInfo();
    }
}