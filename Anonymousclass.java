class Dog{

  void speak(){
    System.out.println("Woof");

  }
}

class Main{
  public static void main(String[] args){
    Dog dog1=new Dog();
    Dog dog2=new Dog(){
      void speak(){
              System.out.println("pomanian Dog says *Ruh Roh*");

      }
    };
    dog1.speak();
    dog2.speak();

  }
}