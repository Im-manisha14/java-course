public class Lorry {
  String model;
  int year;
  Engine engine;

  Lorry(String model, int year, String engineType){
    this.model=model;
    this.year=year;
    this.engine=new Engine(engineType);
  }
  void start(){
    this.engine.start();
    System.out.println("The " + this.model + " lorry is running");
  }
  
}
class Engine{
  String type;

  Engine(String type){
    this.type=type;
  }
  void start(){
    System.out.println("You start the " + this.type + " engine");
  }
}
class LorryMain{
  public static void main(String[] args){
    Lorry lorry=new Lorry("Volvo",2020,"Diesel");
    System.out.println(lorry.model);
    System.out.println(lorry.year);
    System.out.println(lorry.engine.type);

    lorry.start();
  }
}
