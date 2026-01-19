class Animal{
  void eat(){
    System.out.println("Animal eats");
  }
}
class Dog extends Animal{
  void bark(){
    System.out.println("Dog barks");
  }
}

class puppy extends Dog{
  void weep(){
    System.out.println("Puppy weeps");
  }
}

public class HierarchicalInheritance{
  public static void main(String[] args){
    puppy pup=new puppy();
    pup.eat();
    pup.bark();
    pup.weep();
  }
} 