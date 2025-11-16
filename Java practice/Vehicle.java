public class Vehicle{

    String brand;
    int year;
    public Vehicle(String brand, int year){
        this.brand = brand;
        this.year = year;
    }
    public void DisplayInfo(){
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
    }

}