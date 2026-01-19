import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class ArrayListMain{
  public static void main(String[] args){
    ArrayList<Double> list=new ArrayList<>();
    list .add(5.3);
    list.add(6.88);
    list.add(1.4);
    System.out.println(list);

    ArrayList<String>fruits=new ArrayList<>();
    fruits.add("Banana");
    fruits.add("Apple");
    fruits.add("Mango");
    Collections.sort(fruits);
    System.out.println(fruits);

    Scanner sc=new Scanner(System.in);
    ArrayList<String>foods=new ArrayList<>();
    System.out.print("Enter the num of food:");
    int numoffood=sc.nextInt();
    sc.nextLine();
    
    for(int i=1;i<=numoffood;i++){
      System.out.print("Enter food " + i + ":");
      String food=sc.nextLine();
      foods.add(food);
    
    }
    System.out.println(foods);
    sc.close();
  }
}

