interface Prey{
  void flee();
}
interface Predator{
  void hunt();
}
class Rabbit implements Prey{
  public void flee(){
    System.out.println("The rabbit is running away");
  }
}
class Hawk implements Predator{
  public void hunt(){
    System.out.println("The hawk is hunting");
  }
}
class Fish implements Prey, Predator{
  public void flee(){
    System.out.println("The fish is swimming away");
  }
  public void hunt(){
    System.out.println("The fish is hunting for smaller fish");
  }
}
class PreyMain{
  public static void main(String[] args){
    Rabbit rabbit = new Rabbit();
    Hawk hawk = new Hawk();
    rabbit.flee();
    hawk.hunt();
    Fish fish = new Fish();
    fish.flee();
    fish.hunt();
  }
}