import java.util.Scanner;
abstract class Animal {
  abstract void speak();
  
}
class Dog extends Animal{
  void speak(){
    System.out.println("Woof");
  }
}
class Cat extends Animal{
  void speak(){
    System.out.println("Meow");
  }
}

class AnimalMain{
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    Animal animal;
    System.out.println("would you like Dog or Cat? (1 = Dog,2= cat) ");
    int choice=sc.nextInt();
    if(choice==1){
      animal=new Dog();
      animal.speak();
    }
    else if(choice==2){
      animal=new Cat();
      animal.speak();
    }
    else{
      System.out.println("Invalid choice");
    }
  }
}
