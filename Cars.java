public class Cars{
  String model;
  String color;
  int price;

  Cars(String model, String color, int price){
    this.model=model;
    this.color=color;
    this.price=price;
  }
  String getModel(){
    return this.model;
  }
  String getColor(){
    return this.color;
  }
  int getPrice(){
    return this.price;
  }
  void setModel(String model){
    this.model=model;
  }
  void setColor(String color){
    this.color=color;
  }
  void setPrice(int price){
    if(price<0){
      System.out.println("Price cannot be negative"); 
    
    }
    else{
      this.price=price;
      
    } 
    
  }
}
class CarsMain{
  public static void main(String[] args){
    Cars car=new Cars("Honda","Red",30000);
    car.setColor("Blue");
    car.setPrice(-155);
    car.setModel("Toyota");
    
    System.out.println(car.getModel() + " " + car.getColor() + " " + car.getPrice());
  
  }
}