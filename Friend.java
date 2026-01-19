public class Friend {
  String name;
  static int numoffriend;

  Friend(String name){
    this.name=name;
    numoffriend++;
  }

  



public static void main(String[] args){
    Friend Friend1=new Friend("Sam");
    Friend Friend2=new Friend("Manisha");
    Friend Friend3=new Friend("Devi");
    
    System.out.println("You have" +" " + numoffriend +" " + "total friends");
}
}
