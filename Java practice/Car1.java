interface Drivable {
    void start();
    void stop();
}
 class Car1 implements Drivable{
   public void start(){
        System.out.println("Car is starting");
    }
  public  void stop(){
        System.out.println("Car is stopping");
    }

}
class bike implements Drivable{
    public void start(){
        System.out.println("Bike is starting");
    }
   public void stop(){
        System.out.println("Bike is stopping");
    }
    public static void main(String[] args) {
        Drivable myCar = new Car1();
        myCar.start();
        myCar.stop();
System.out.println("-------------------");
        Drivable myBike = new bike();
        myBike.start();
        myBike.stop();
    }
}