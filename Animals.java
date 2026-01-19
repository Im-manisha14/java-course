class Animals {
    void move() {
        System.out.println("moving");
    }
   
    public static void main(String[] args) {
        Animals a1 = new Dog();
       
        Animals a2 = new Fish();

        a1.move();
        a2.move();
       
    }
}



class Dog extends Animals {
  
    void move() {
        System.out.println("running");
    }
}



class Fish extends Animals {
    
    void move() {
        System.out.println("swimming");
    }
}

