public class Anima {
  void move(){
    System.out.println("This animal is moving");
  }

  public static void main(String[] args){
    Dog dog=new Dog();
    Cat cat=new Cat();
    Fish fish=new Fish();

    dog.move();
    cat.move();
    fish.move();
    fish.swimming();
  }
}
class Dog extends Anima{

}
class Cat extends Anima{

}

class Fish extends Anima{
  void swimming(){
    System.out.println("Fish is swimming");
  }

}

