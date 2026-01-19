class Bike {
  String brand;
  int price;
  String color;

  Bike(String brand, int price, String color){
    this.brand=brand;
    this.price=price;
    this.color=color;
  }
  public String toString(){
    return brand + " " + price + " " +  color;
  }


  
}

public class TestBike {
  public static void main(String[] args){
    Bike bike=new Bike("KTM",150000,"Orange");
    System.out.println(bike);
  }
}


