public class Car {

    String color;
    String model;

    // Constructor
    Car(String color, String model) {
        this.color = color;
        this.model = model;
    }

    // Method
    void drive() {
        System.out.println("You are driving the " + this.color + " " + this.model + " car");
    }

    // Main method
    public static void main(String[] args) {
        Car Car1 = new Car("Red", "BMW");
        Car Car2 =new Car("Blue", "Audi");
        Car Car3 = new Car("green", "Toyota");
        Car[] Cars = {Car1,Car2,Car3};
        for(Car Car: Cars){
          Car.color = "Black";
        }
        for (Car car : Cars) {
            car.drive();
        }
       
    }
}
