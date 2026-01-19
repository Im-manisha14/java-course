abstract class Vehicle {
  abstract void go();

  
}
class Car extends Vehicle {
  public void go() {
    System.out.println("The car is driving");
  }
}
class Bike extends Vehicle {
  public void go() {
    System.out.println("The bike is pedaling");
  }
}
class Boat extends Vehicle {
  public void go() {
    System.out.println("The boat is sailing");
  }
}
class VehicleMain {
  public static void main(String[] args) {
    Car car = new Car();
    Bike bike = new Bike();
    Boat boat = new Boat();
    Vehicle[] vehicles = {car, bike, boat};
    for (Vehicle v : vehicles) {
      v.go();
    }
  } 
}
